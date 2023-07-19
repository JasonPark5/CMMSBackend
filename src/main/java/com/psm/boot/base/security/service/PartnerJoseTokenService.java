package com.psm.boot.base.security.service;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.xml.bind.ValidationException;

import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import com.nimbusds.jwt.JWTClaimsSet;
import com.psm.boot.base.config.JwtSettings;
import com.psm.boot.base.security.auth.UserContext;
import com.psm.boot.base.security.auth.jwt.extractor.TokenExtractor;
import com.psm.boot.base.security.exception.ExceptionCode;
import com.psm.boot.base.security.exception.RestAuthException;
import com.psm.boot.base.security.model.AuthRequestInfoParam;
import com.psm.boot.base.security.model.LoginLog;
import com.psm.boot.base.security.model.LoginLogType;
import com.psm.boot.base.security.model.PartnerLoginUserModel;
import com.psm.boot.base.security.model.token.JwtJoseToken;
import com.psm.boot.base.security.model.token.JwtToken;
import com.psm.boot.base.security.model.token.JwtTokenFactory;
import com.psm.boot.base.security.model.token.RawAccessJoseJwtToken;
import com.psm.boot.base.security.model.token.RawRefreshJoseJwtToken;
import com.psm.boot.base.security.model.token.TokenResponse;
import com.psm.boot.base.security.model.token.UserTokenStore;
import com.psm.boot.base.security.util.DateFormat;
import com.psm.boot.base.security.util.DateFormatConverter;
import com.psm.boot.base.security.util.UserContextName;

@Service
public class PartnerJoseTokenService {

    private static final Logger logger = LoggerFactory.getLogger(PartnerJoseTokenService.class);

    @Autowired
    private JwtSettings jwtSettings;

    @Autowired
    private JwtTokenFactory tokenFactory;

    @Autowired
    @Qualifier("jwtHeaderTokenExtractor")
    private TokenExtractor tokenExtractor;

    @Value("${spring.profiles.active}")
    private String springProfiles;

    @Autowired
    private PartnerLoginUserService loginUserService;

    @Autowired
    private UserTokenStoreService userTokenStoreService;

    @Autowired
    private LoginLogService loginLogService;

    /**
     * 토큰생성
     * 
     * @param userId
     * @param userPwd
     * @return
     * @throws RestAuthException
     */
    public JwtJoseToken makeToken(String userId, String userPwd, AuthRequestInfoParam reqInfo) throws RestAuthException {
        return makeToken(userId, userPwd, "", reqInfo);
    }

    public JwtJoseToken makeToken(String loginId, String loginPwd, String userOtpPwd, AuthRequestInfoParam reqInfo) throws RestAuthException {

        PartnerLoginUserModel user = null;
        try {
            user = loginUserService.getUserByPortalId(loginId);
        } catch (Exception ex) {
            // 파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        if (user == null) {
            // 파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
        }
        
        if (!user.getPortalConnFlag().equals("Y")) {
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "협력업체 포탈접속이 불가능한 업체입니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        // 파트너 비밀번호 SHA3_256으로 암호화
        String sha256hex = DigestUtils.sha256Hex(loginPwd);
        if (!sha256hex.equalsIgnoreCase(user.getPortalPw())) {
            // 파트너 인증에 실패했습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다.", "WRONG_PASSWORD");
        }

        DateFormatConverter conv = new DateFormatConverter();
        LocalDateTime currentTime = LocalDateTime.now();
        Date sysDate = Date.from(currentTime.plusMinutes(jwtSettings.getTokenExpirationTime()).atZone(ZoneId.systemDefault()).toInstant());
        Date dateRefresh = Date.from(currentTime.plusMinutes(jwtSettings.getRefreshTokenExpTime()).atZone(ZoneId.systemDefault()).toInstant());

        List<GrantedAuthority> roles = new ArrayList<GrantedAuthority>();
        roles.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
        
        UserContext userContext = UserContext.create(user.getVendorCd(), user.getVendorName(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(sysDate), "", "", roles);

        JwtToken accessToken = tokenFactory.createAccessNimbusJwtToken(userContext);

        UserContext userContextRefresh = UserContext.create(user.getVendorCd(), user.getVendorName(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(dateRefresh), "", "", roles);

        JwtToken refreshToken = tokenFactory.createRefreshNimbusToken(userContextRefresh);

        UserTokenStore userTokenStore = userTokenStoreService.insert(user.getVendorCd(), refreshToken.getToken(), accessToken.getToken(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(sysDate));

        if (userTokenStore == null) {
            // 파트너 인증에 실패했습니다. 토큰 저장에 실패 했습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 토큰 저장에 실패 했습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        // 로그인로그
        this.writeLoginLog(new LoginLog(LoginLogType.IN.name(), userContext.getUsername(), userContext.getDispname(), accessToken.getToken(), false, "", reqInfo.getClientIP(), "", ""));

        return new JwtJoseToken(user.getVendorCd(), accessToken.getToken(), refreshToken.getToken());
    }

    /**
     *
     * @param tokenPayload
     * @return
     * @throws RestAuthException
     * @throws ValidationException
     */
    public boolean clearUserLoginInfo(String tokenPayload, AuthRequestInfoParam reqInfo) throws RestAuthException, ValidationException {
    	TokenResponse res = this.clearToken(tokenPayload, reqInfo);
        if (res == null) {
            // 파트너 인증에 실패했습니다. 로그아웃시 토큰정보를 알수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 로그아웃시 토큰정보를 알수 없습니다.", ExceptionCode.INVALID.name());
        }
        // 로그인 토큰 정보를 Clear한다.
        userTokenStoreService.clearLoginInfo(res.getUserid());

        this.writeLoginLog(new LoginLog(LoginLogType.OU.name(), res.getUserid(), res.getDispname(), tokenPayload, false, "", reqInfo.getClientIP(), "", ""));

        return true;
    }

    /**
     * 로그인로그처리 비동기 서비스
     * 
     * @param loginLog
     */
    @Async
    private void writeLoginLog(LoginLog loginLog) {
        try {
            loginLogService.createLoginLog(loginLog);
        } catch (ValidationException e) {
            logger.error("### SHE ### Fail to write Login/Logout Log");
        }
    }

    /**
     * 토큰 유효성 검증
     * 
     * @param tokenPayload
     * @return
     * @throws RestException
     * @throws ValidationException
     */
    public TokenResponse validateToken(String tokenPayload, AuthRequestInfoParam reqInfo) throws RestAuthException, ValidationException {
        RawAccessJoseJwtToken rawToken = new RawAccessJoseJwtToken(tokenPayload);

        JWTClaimsSet jwsClaims;
        try {
            jwsClaims = rawToken.parseClaims(jwtSettings.getTokenSigningKey());
        } catch (ValidationException e) {
            if (ExceptionCode.INVALID.errorCode().equalsIgnoreCase(e.getErrorCode())) {
                // 파트너 인증에 실패했습니다. 잘못된 토큰입니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 잘못된 토큰입니다.", ExceptionCode.UNAUTHORIZED.name());
            } else if (ExceptionCode.ACCESS_EXPIRED.errorCode().equalsIgnoreCase(e.getErrorCode())) {
                // 파트너 인증에 실패했습니다. 토큰이 만료되었습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 토큰이 만료되었습니다.", ExceptionCode.ACCESS_EXPIRED.name());
            } else {
                // 파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
            }
        }

        TokenResponse res = this.getInfo(jwsClaims);
        return res;
    }

    public TokenResponse clearToken(String tokenPayload, AuthRequestInfoParam reqInfo) throws ValidationException {
        RawAccessJoseJwtToken rawToken = new RawAccessJoseJwtToken(tokenPayload);
        JWTClaimsSet jwsClaims;
        try {
            jwsClaims = rawToken.parseClaims(jwtSettings.getTokenSigningKey());
        } catch (ValidationException e) {
            return null;
        }

        TokenResponse res = this.getInfo(jwsClaims);
        return res;
    }

    /**
     * 토큰의 정보를 TokenResponse로 반환
     * 
     * @param jwsClaims
     * @return
     */
    private TokenResponse getInfo(JWTClaimsSet jwsClaims) {
        @SuppressWarnings("unchecked")
        List<String> scopes = (List<String>) jwsClaims.getClaim(UserContextName.scopes.name());
        DateFormatConverter conv = new DateFormatConverter();

        logger.debug("#########만료일#########" + jwsClaims.getExpirationTime());
        logger.debug("### 만료일 ### " + jwsClaims.getClaim(UserContextName.expiredtime.name()));

        SimpleDateFormat df = new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss));
        Date jwsexpiredTime = jwsClaims.getExpirationTime();
        @SuppressWarnings("unused")
        String expiredTime = df.format(jwsexpiredTime);

        return new TokenResponse("valid is ok!", jwsClaims.getSubject(), jwsClaims.getClaim(UserContextName.userid.name()).toString(), (String) jwsClaims.getClaim(UserContextName.dispname.name()), scopes.stream().collect(Collectors.joining(",")), (String) jwsClaims.getClaim(UserContextName.clientip.name()),
                (String) jwsClaims.getClaim(UserContextName.expiredtime.name()));
    }

    public JwtJoseToken issueRefreshToken(String tokenPayload, AuthRequestInfoParam reqInfo) throws RestAuthException, ValidationException {
        RawRefreshJoseJwtToken rawToken = new RawRefreshJoseJwtToken(tokenPayload);
        JWTClaimsSet jwsClaims;
        try {
            jwsClaims = rawToken.parseClaims(jwtSettings.getTokenSigningKey());
        } catch (ValidationException e) {
            if (ExceptionCode.INVALID.errorCode().equalsIgnoreCase(e.getErrorCode())) {
                // 파트너 인증에 실패했습니다. 잘못된 토큰입니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 잘못된 토큰입니다.", ExceptionCode.UNAUTHORIZED.name());
            } else if (ExceptionCode.REFRESH_EXPIRED.errorCode().equalsIgnoreCase(e.getErrorCode())) {
                // 파트너 인증에 실패했습니다. 토큰이 만료되었습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 토큰이 만료되었습니다.", ExceptionCode.REFRESH_EXPIRED.name());
            } else {
                // 파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
            }
        }

        String userId = jwsClaims.getClaim(UserContextName.userid.name()).toString();

        PartnerLoginUserModel user;
        try {
            user = loginUserService.getUserByVendorCd(userId);
        } catch (Exception e) {
            // 파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 파트너를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        LocalDateTime currentTime = LocalDateTime.now();
        Date nowDate = Date.from(currentTime.plusMinutes(jwtSettings.getTokenExpirationTime()).atZone(ZoneId.systemDefault()).toInstant());
        DateFormatConverter conv = new DateFormatConverter();

        // 임시로 권한을 주어야 함.
        List<GrantedAuthority> roles = new ArrayList<GrantedAuthority>();
        roles.add(new SimpleGrantedAuthority("ROLE_ADMIN"));

        // AccessToken 생성
        UserContext userContext = UserContext.create(user.getVendorCd(), user.getVendorName(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(nowDate), "", "", roles);

        JwtToken accessToken = tokenFactory.createAccessNimbusJwtToken(userContext);
        // 190108 : refresh_token로 재발급시킴.
        JwtToken refreshToken = tokenFactory.createRefreshNimbusToken(userContext);

        // 토큰발급후 발급된 정보를 업데이트
        UserTokenStore userTokenStore = userTokenStoreService.insert(user.getVendorCd(), refreshToken.getToken(), accessToken.getToken(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(nowDate));

        if (userTokenStore == null) {
            // 파트너 인증에 실패했습니다. 토큰 저장에 실패 했습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "파트너 인증에 실패했습니다. 토큰 저장에 실패 했습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        return new JwtJoseToken(user.getVendorCd(), accessToken.getToken(),
                refreshToken.getToken());
    }
}