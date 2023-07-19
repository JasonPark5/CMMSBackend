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
import org.apache.commons.lang3.StringUtils;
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
import com.psm.boot.base.fcm.model.FcmTokenModel;
import com.psm.boot.base.fcm.service.FcmTokenService;
import com.psm.boot.base.security.auth.UserContext;
import com.psm.boot.base.security.auth.jwt.extractor.TokenExtractor;
import com.psm.boot.base.security.exception.ExceptionCode;
import com.psm.boot.base.security.exception.RestAuthException;
import com.psm.boot.base.security.model.AuthRequestInfoParam;
import com.psm.boot.base.security.model.LoginLog;
import com.psm.boot.base.security.model.LoginLogType;
import com.psm.boot.base.security.model.LoginUserModel;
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
import com.psm.boot.base.utils.AES256Util;
import com.psm.boot.sys.model.EnvSetMstModel;
import com.psm.boot.sys.service.EnvSetMstService;

@Service
public class JoseTokenService {

    private static final Logger logger = LoggerFactory.getLogger(JoseTokenService.class);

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
    private LoginUserService loginUserService;

    @Autowired
    private UserTokenStoreService userTokenStoreService;

    @Autowired
    private LoginLogService loginLogService;
	@Autowired
	private EnvSetMstService envSetMstService;
    @Autowired
    private FcmTokenService fcmTokenService;

    /**
     * 토큰생성
     * 
     * @param userId
     * @param userPwd
     * @return
     * @throws RestAuthException
     */
    public JwtJoseToken makeToken(String userId, String userPwd, String fcmToken, String deviceType, AuthRequestInfoParam reqInfo) throws RestAuthException, Exception {
        AES256Util aes256Util = new AES256Util();
        return makeToken(userId, aes256Util.fullDecode(userPwd), fcmToken, "", deviceType, reqInfo);
    }

    public JwtJoseToken makeToken(String loginId, String loginPwd, String fcmToken, String userOtpPwd, String deviceType, AuthRequestInfoParam reqInfo) throws RestAuthException {
    	boolean isFirstLoginInitPwd = false;
    	boolean isUnderContruction = false;
    	String underMsg = "";

		try {
			EnvSetMstModel _model1 = envSetMstService.getEnvSetMst("UNDER_CONSTRUCTION");
			if (_model1.getAttrVal01().equals("Y")) {
				isUnderContruction = true;
				underMsg = _model1.getDescription();
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
    	// 환경설정값 읽어오기 (초기비밀번호 접속여부)
    	try {
			EnvSetMstModel _model1 = envSetMstService.getEnvSetMst("USER_PASSWORD_CHANGE");
			if (_model1.getAttrVal01().equals("Y")) {
				EnvSetMstModel _model2 = envSetMstService.getEnvSetMst("USER_PASSWORD_INIT");
				if (_model2.getAttrVal01().equals(loginPwd)) {
					isFirstLoginInitPwd = true;
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        LoginUserModel user = null;
        try {
            user = loginUserService.getUserByLoginId(loginId);
        } catch (Exception ex) {
            // 사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        if (user == null) {
            // 사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        // 사용자 비밀번호 SHA3_256으로 암호화
        String sha256hex = DigestUtils.sha256Hex(loginPwd);
        if (!sha256hex.equalsIgnoreCase(user.getLoginPwd())) {
            // 사용자 인증에 실패했습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다.", "WRONG_PASSWORD");
        }
        if (isFirstLoginInitPwd) {
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "초기비밀번호로 접속하셨습니다. 비밀번호를 변경하시기 바랍니다.", "INIT_PASSWORD");
        }
        if (user.getIsPassChange() > 0) {
        	throw new RestAuthException(HttpStatus.UNAUTHORIZED, "비밀번호 변경하신 지 " + user.getPassDatePassword() + "일이 경과되었습니다.", "PASS_PASSWORD");
        }
        if (isUnderContruction && !user.getLoginId().equals("admin")) {
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, underMsg, "UNDER_CONSTRUCTION");
        }

        DateFormatConverter conv = new DateFormatConverter();
        LocalDateTime currentTime = LocalDateTime.now();
        Date sysDate = Date.from(currentTime.plusMinutes(jwtSettings.getTokenExpirationTime()).atZone(ZoneId.systemDefault()).toInstant());
        Date dateRefresh = Date.from(currentTime.plusMinutes(jwtSettings.getRefreshTokenExpTime()).atZone(ZoneId.systemDefault()).toInstant());

        // 이중로그인방지처리
        // userTokenStore에 저장된 정보가 있고, 만료일이 아직 안지난것중에서
        // - 아이피가 다른 경우
        /*
        UserTokenStore oldUserTokenStore = userTokenStoreService.getUserTokenStore(user.getUserId());

        if (oldUserTokenStore != null && !StringUtil.isEmpty(oldUserTokenStore.getExpiredTime()) && !StringUtil.isEmpty(oldUserTokenStore.getIpAddr()) && !StringUtil.isEmpty(oldUserTokenStore.getAccessToken())
                && ("local".equalsIgnoreCase(springProfiles))) {
            Date currDate = Date.from(currentTime.atZone(ZoneId.systemDefault()).toInstant());
            if (currDate.compareTo(DateUtil.stringToDate(oldUserTokenStore.getExpiredTime(), DateFormat.yyyyMMddhhmmss)) < 0) {
                // 만료일이 아직 지나지 않은것.
                if (userId.equalsIgnoreCase(oldUserTokenStore.getUserId()) && (!reqInfo.getClientIP().equalsIgnoreCase(oldUserTokenStore.getIpAddr()))) {
                    // 다른 기기에서 접속된 기록이 있습니다.
                    throw new RestAuthException(HttpStatus.UNAUTHORIZED, "다른 기기에서 접속된 기록이 있습니다.", ExceptionCode.CONCURRENT_EXPIRED.name());
                } else {
                    logger.debug("### CONCURRENT_EXPIRED DEBUG ");
                }
            }
        }
        */

        List<GrantedAuthority> roles = new ArrayList<GrantedAuthority>();
        roles.add(new SimpleGrantedAuthority("ROLE_ADMIN"));

        UserContext userContext = UserContext.create(user.getUserId(), user.getUserName(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(sysDate), "", "", roles);

        JwtToken accessToken = tokenFactory.createAccessNimbusJwtToken(userContext);

        UserContext userContextRefresh = UserContext.create(user.getUserId(), user.getUserName(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(dateRefresh), "", "", roles);

        JwtToken refreshToken = tokenFactory.createRefreshNimbusToken(userContextRefresh);

        UserTokenStore userTokenStore = userTokenStoreService.insert(user.getUserId(), refreshToken.getToken(), accessToken.getToken(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(sysDate));

        if (userTokenStore == null) {
            // 사용자 인증에 실패했습니다. 토큰 저장에 실패 했습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰 저장에 실패 했습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        // 로그인로그
        this.writeLoginLog(new LoginLog(LoginLogType.IN.name(), userContext.getUsername(), userContext.getDispname(), accessToken.getToken(), false, "", reqInfo.getClientIP(), "", deviceType));

        /* Firebase Cloud Messaging(Push) */
        // 모바일 로그인 했을때만 로직 타기
        if (StringUtils.isNotBlank(fcmToken)) {
            FcmTokenModel fcmTokenModel = new FcmTokenModel();
            fcmTokenModel.setUserId(loginId);
            fcmTokenModel.setClientToken(fcmToken);
            if(fcmTokenService.getFindToken(loginId) > 0) {
                fcmTokenService.updateFcmToken(fcmTokenModel); // 기기 변경 되었을경우 사용자를 찾아 token update
            } else {
                fcmTokenService.insertFcmToken(fcmTokenModel);
            }
        }
        /* END */

        return new JwtJoseToken(user.getUserId(), accessToken.getToken(), refreshToken.getToken());
    }

    /**
     * Google OTP SecretKey 생성
     * 
     * @return
     */
//    private String generateSecretKey() {
//        byte[] buffer = new byte[5 + 5 * 5];
//        new Random().nextBytes(buffer);
//        Base32 codec = new Base32();
//        byte[] secretKey = Arrays.copyOf(buffer, 5);
//        byte[] bEncodedKey = codec.encode(secretKey);
//
//        // 생성된 Key!
//        String encodedKey = new String(bEncodedKey);
//
//        return encodedKey;
//    }

    /**
     * Google OTP QR코드생성
     * 
     * @param user
     * @param host
     * @param secret
     * @return
     */
//    private String getQRBarcodeURL(String user, String host, String secret) {
//        String format = "http://chart.apis.google.com/chart?cht=qr&chs=200x200&chl=otpauth://totp/%s@%s?secret=%s&chld=H|0";
//        return String.format(format, user, host, secret);
//    }

    /**
     * Google OTP 비밀번호 일치 여부
     * 
     * @param secret
     * @param code
     * @param t
     * @return
     * @throws NoSuchAlgorithmException
     * @throws InvalidKeyException
     */
//    private boolean check_code(String secret, long code, long t) throws NoSuchAlgorithmException, InvalidKeyException {
//        Base32 codec = new Base32();
//        byte[] decodedKey = codec.decode(secret);
//        int window = 3;
//        for (int i = -window; i <= window; ++i) {
//            long hash = verifyGoogleOtp(decodedKey, t + i);
//
//            if (hash == code) {
//                return true;
//            }
//        }
//        return false;
//    }

    /**
     * Google OTP 비밀번호 일치 여부
     * 
     * @param key
     * @param t
     * @return
     * @throws NoSuchAlgorithmException
     * @throws InvalidKeyException
     */
//    private int verifyGoogleOtp(byte[] key, long t) throws NoSuchAlgorithmException, InvalidKeyException {
//        byte[] data = new byte[8];
//        long value = t;
//        for (int i = 8; i-- > 0; value >>>= 8) {
//            data[i] = (byte) value;
//        }
//
//        SecretKeySpec signKey = new SecretKeySpec(key, "HmacSHA1");
//        Mac mac = Mac.getInstance("HmacSHA1");
//        mac.init(signKey);
//        byte[] hash = mac.doFinal(data);
//
//        int offset = hash[20 - 1] & 0xF;
//
//        long truncatedHash = 0;
//        for (int i = 0; i < 4; ++i) {
//            truncatedHash <<= 8;
//            truncatedHash |= (hash[offset + i] & 0xFF);
//        }
//
//        truncatedHash &= 0x7FFFFFFF;
//        truncatedHash %= 1000000;
//
//        return (int) truncatedHash;
//    }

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
            // 사용자 인증에 실패했습니다. 로그아웃시 토큰정보를 알수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 로그아웃시 토큰정보를 알수 없습니다.", ExceptionCode.INVALID.name());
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
                // 사용자 인증에 실패했습니다. 잘못된 토큰입니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 잘못된 토큰입니다.", ExceptionCode.UNAUTHORIZED.name());
            } else if (ExceptionCode.ACCESS_EXPIRED.errorCode().equalsIgnoreCase(e.getErrorCode())) {
                // 사용자 인증에 실패했습니다. 토큰이 만료되었습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰이 만료되었습니다.", ExceptionCode.ACCESS_EXPIRED.name());
            } else {
                // 사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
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
                // 사용자 인증에 실패했습니다. 잘못된 토큰입니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 잘못된 토큰입니다.", ExceptionCode.UNAUTHORIZED.name());
            } else if (ExceptionCode.REFRESH_EXPIRED.errorCode().equalsIgnoreCase(e.getErrorCode())) {
                // 사용자 인증에 실패했습니다. 토큰이 만료되었습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰이 만료되었습니다.", ExceptionCode.REFRESH_EXPIRED.name());
            } else {
                // 사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
            }
        }

        String userId = jwsClaims.getClaim(UserContextName.userid.name()).toString();

        LoginUserModel user;
        try {
            user = loginUserService.getUserByUserId(userId);
        } catch (Exception e) {
            // 사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 사용자를 찾을 수 없습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        LocalDateTime currentTime = LocalDateTime.now();
        Date nowDate = Date.from(currentTime.plusMinutes(jwtSettings.getTokenExpirationTime()).atZone(ZoneId.systemDefault()).toInstant());
        DateFormatConverter conv = new DateFormatConverter();

        // 임시로 권한을 주어야 함.
        List<GrantedAuthority> roles = new ArrayList<GrantedAuthority>();
        roles.add(new SimpleGrantedAuthority("ROLE_ADMIN"));

        // AccessToken 생성
        UserContext userContext = UserContext.create(user.getUserId(), user.getUserName(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(nowDate), "", "", roles);

        JwtToken accessToken = tokenFactory.createAccessNimbusJwtToken(userContext);
        // 190108 : refresh_token로 재발급시킴.
        JwtToken refreshToken = tokenFactory.createRefreshNimbusToken(userContext);

        // 토큰발급후 발급된 정보를 업데이트
        UserTokenStore userTokenStore = userTokenStoreService.insert(user.getUserId(), refreshToken.getToken(), accessToken.getToken(), reqInfo.getClientIP(), new SimpleDateFormat(conv.convertToDatabaseColumn(DateFormat.yyyyMMddhhmmss)).format(nowDate));

        if (userTokenStore == null) {
            // 사용자 인증에 실패했습니다. 토큰 저장에 실패 했습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰 저장에 실패 했습니다.", ExceptionCode.UNAUTHORIZED.name());
        }

        return new JwtJoseToken(user.getUserId(), accessToken.getToken(),
                refreshToken.getToken());
    }
}