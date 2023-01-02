package com.psm.boot.base.security.auth;

import org.springframework.security.core.Authentication;

public interface IAuthenticationFacade {

    Authentication getAuthentication();

    String getUserName(String defaultUserName);

    String getDispName();

    String getAccessToken();

    String getRefreshToken();
}
