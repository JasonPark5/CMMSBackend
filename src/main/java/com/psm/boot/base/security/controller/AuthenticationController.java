package com.psm.boot.base.security.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.ValidationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.base.config.JwtSettings;
import com.psm.boot.base.security.auth.IAuthenticationFacade;
import com.psm.boot.base.security.auth.jwt.extractor.TokenExtractor;
import com.psm.boot.base.security.exception.ExceptionCode;
import com.psm.boot.base.security.exception.RestAuthException;
import com.psm.boot.base.security.model.AuthRequestInfoParam;
import com.psm.boot.base.security.model.RequestAuthentication;
import com.psm.boot.base.security.model.RestOkResponse;
import com.psm.boot.base.security.model.UserInfoDeptModel;
import com.psm.boot.base.security.model.UserInfoModel;
import com.psm.boot.base.security.model.UserInfoUserModel;
import com.psm.boot.base.security.model.UserInfoVendorModel;
import com.psm.boot.base.security.model.token.JwtJoseToken;
import com.psm.boot.base.security.model.token.TokenResponse;
import com.psm.boot.base.security.service.JoseTokenService;
import com.psm.boot.base.security.service.LoginUserService;
import com.psm.boot.base.security.util.AuthUtil;
import com.psm.boot.mdm.model.UserModel;
import com.psm.boot.mdm.service.UserService;

@RestController
@RequestMapping("api/auth")
public class AuthenticationController {

    @Autowired
    @Qualifier("jwtHeaderTokenExtractor")
    private TokenExtractor tokenExtractor;

    @Autowired
    private JwtSettings jwtSettings;

    @Autowired
    private JoseTokenService joseTokenService;

    @Autowired
    private IAuthenticationFacade authenticationFacade;
    
    @Autowired
    private LoginUserService loginUserService;
	@Autowired
	private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<JwtJoseToken> login(@RequestBody RequestAuthentication account, HttpServletRequest request, HttpServletResponse response) throws RestAuthException, Exception {
        if (account.getLoginId() == null || account.getLoginPwd() == null) {
            // 사용자 아이디와 암호를 입력하세요.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 아이디와 암호를 입력하세요.", ExceptionCode.UNAUTHORIZED.name());
        }

        AuthRequestInfoParam authParam = new AuthRequestInfoParam.Builder().setClientIP(AuthUtil.getClientIpAddress(request, request.getHeader(jwtSettings.getLocalIp()))).setConnService(request.getRequestURL().toString().toUpperCase()).build();

        // Google OTP
        // JwtJoseToken token = joseTokenService.makeToken(account.getUserId(),
        // account.getPassword(), account.getUserOtpPass(), authParam);
        return ResponseEntity.ok().body(joseTokenService.makeToken(account.getLoginId(), account.getLoginPwd(), account.getFcmToken(), account.getDeviceType(), authParam));
    }

    @PostMapping(value = "/logout", headers = "Accept=application/json;charset=UTF-8")
    public ResponseEntity<RestOkResponse> userLogOut(HttpServletRequest request) throws RestAuthException, ValidationException {

        if(request.getHeader(jwtSettings.getTokenHeader()) == null) {
            Map<String, String> returnResult = new HashMap<String, String>();
            returnResult.put("isOk", "true");
            return new ResponseEntity<RestOkResponse>(new RestOkResponse(returnResult), HttpStatus.OK);
        }

        String tokenPayload = tokenExtractor.extract(request.getHeader(jwtSettings.getTokenHeader()));

        AuthRequestInfoParam authParam = new AuthRequestInfoParam.Builder().setClientIP(AuthUtil.getClientIpAddress(request, request.getHeader(jwtSettings.getLocalIp()))).setConnService(request.getRequestURL().toString().toUpperCase()).build();

        Boolean isOk = joseTokenService.clearUserLoginInfo(tokenPayload, authParam);

        Map<String, String> returnResult = new HashMap<String, String>();
        returnResult.put("isOk", isOk ? "true" : "false");
        return new ResponseEntity<RestOkResponse>(new RestOkResponse(returnResult), HttpStatus.OK);
    }

    @GetMapping(value = "/valid", headers = "Accept=application/json;charset=UTF-8")
    public ResponseEntity<TokenResponse> validateAccessToken(HttpServletRequest request) throws RestAuthException, ValidationException {

        String tokenPayload = tokenExtractor.extract(request.getHeader(jwtSettings.getTokenHeader()));

        AuthRequestInfoParam authParam = new AuthRequestInfoParam.Builder().setClientIP(AuthUtil.getClientIpAddress(request, request.getHeader(jwtSettings.getLocalIp()))).setConnService(request.getRequestURL().toString().toUpperCase()).build();

        TokenResponse res = joseTokenService.validateToken(tokenPayload, authParam);
        return ResponseEntity.ok(res);
    }

    @GetMapping(value = "/refresh")
    public ResponseEntity<JwtJoseToken> updateRefreshToken(HttpServletRequest request) throws RestAuthException, ValidationException {
        /**
         * Refresh Token으로 AccessToken을 발급한다. 만약, Refresh Token이 만료되었다면 409 오류를
         * 반환, 인증이 성공하면 AccessToken, RefreshToken(이전 RefreshToken)을 발급.
         */
        String tokenPayload = tokenExtractor.extract(request.getHeader(jwtSettings.getTokenHeader()));

        AuthRequestInfoParam authParam = new AuthRequestInfoParam.Builder().setClientIP(AuthUtil.getClientIpAddress(request, request.getHeader(jwtSettings.getLocalIp()))).setConnService(request.getRequestURL().toString().toUpperCase()).build();

        JwtJoseToken res = joseTokenService.issueRefreshToken(tokenPayload, authParam);
        return ResponseEntity.ok(res);
    }
    
    @GetMapping("/user/info")
    public ResponseEntity<UserInfoModel> getUserByToken(HttpServletRequest request) throws Exception {
        String userId = authenticationFacade.getUserName("");
        UserInfoModel loginUserInfo = this.loginUserService.getUserByToken(userId, request.getParameter("deviceTypeCd")+"");
        return ResponseEntity.ok().body(loginUserInfo);
    }
    
    @GetMapping("/user/info/depts")
    public ResponseEntity<List<UserInfoDeptModel>> getUserInfoDepts() throws Exception {
        return ResponseEntity.ok().body(this.loginUserService.getUserInfoDepts());
    }
    
    @GetMapping("/user/info/users")
    public ResponseEntity<List<UserInfoUserModel>> getUserInfoUsers() throws Exception {
    	return ResponseEntity.ok().body(this.loginUserService.getUserInfoUsers());
    }
    
    @GetMapping("/user/info/vendors")
    public ResponseEntity<List<UserInfoVendorModel>> getUserInfoVendors() throws Exception {
    	return ResponseEntity.ok().body(this.loginUserService.getUserInfoVendors());
    }

	/**
	 * 초기 비밀번호 변경
	 * @param 
	 * @return
	 */
    @PostMapping(value="/user/changepw")
	public ResponseEntity<String> changeUserPwInit(@RequestBody UserModel model) throws Exception {
		return ResponseEntity.ok(userService.changeUserPwInit(model));
	}
    
    /**
     * 비밀번호 다음에 변경
     * @param 
     * @return
     */
    @PutMapping(value="/user/nextChangePw")
    public ResponseEntity<Integer> nextChangeUserPw(@RequestBody UserModel model) throws Exception {
    	return ResponseEntity.ok(userService.nextChangeUserPw(model));
    }
}
