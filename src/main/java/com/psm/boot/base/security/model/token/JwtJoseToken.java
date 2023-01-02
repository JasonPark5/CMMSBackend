package com.psm.boot.base.security.model.token;

import java.io.Serializable;

import lombok.Data;

@Data
public class JwtJoseToken implements Serializable {

    private static final long serialVersionUID = 1L;
    private String userId;
    private String accessToken;
    private String refreshToken;
    private String otpYn;
    private String otpSecKey;
    private String otpUrl;

    protected JwtJoseToken() {

    }

    public JwtJoseToken(String userId, String accessToken, String refreshToken) {
        super();
        this.userId = userId;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.otpYn = "N";
    }

    public JwtJoseToken(String userId, String accessToken, String refreshToken, String otpYn, String otpSecKey, String otpUrl) {
        super();
        this.userId = userId;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.otpYn = otpYn;
        this.otpSecKey = otpSecKey;
        this.otpUrl = otpUrl;
    }
}
