package com.psm.boot.base.security.auth.ajax;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import com.psm.boot.base.security.auth.UserContext;
import com.psm.boot.base.security.exception.ExceptionCode;
import com.psm.boot.base.security.exception.RestAuthException;
import com.psm.boot.base.security.model.LoginUserModel;
import com.psm.boot.base.security.service.LoginUserService;


@Component
public class AjaxAuthenticationProvider implements AuthenticationProvider {
    private final BCryptPasswordEncoder encoder;

    private final LoginUserService loginUserService;

    @Autowired
    public AjaxAuthenticationProvider(final LoginUserService loginUserService, final BCryptPasswordEncoder encoder) {
        this.loginUserService = loginUserService;
        this.encoder = encoder;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        Assert.notNull(authentication, "No authentication data provided");

        String userId = (String) authentication.getPrincipal();
        String pwd = (String) authentication.getCredentials();

        LoginUserModel user;
        try {
            try {
                user = loginUserService.getUserByUserId(userId);
            } catch (Exception e) {
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "Authentication Failed. User not found: " + userId, ExceptionCode.UNAUTHORIZED.name());
            }
        } catch (RestAuthException e) {
            throw new BadCredentialsException("Authentication Failed. Username or Password not valid.");
        }

        if (!encoder.matches(pwd, user.getLoginPwd())) {
            throw new BadCredentialsException("Authentication Failed. Username or Password not valid.");
        }
        List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();

        UserContext userContext = UserContext.create(user.getUserId(), user.getUserName(), "", "", "", "", authorities);

        return new UsernamePasswordAuthenticationToken(userContext, null, userContext.getAuthorities());
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return (UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication));
    }
}
