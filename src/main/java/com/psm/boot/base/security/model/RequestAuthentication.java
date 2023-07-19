package com.psm.boot.base.security.model;

import java.io.Serializable;

import lombok.Data;

@Data
public class RequestAuthentication implements Serializable {

    private static final long serialVersionUID = 3484701944527809610L;

    private String loginId;
    private String loginPwd;
    private String fcmToken;
    private String deviceType;

    public RequestAuthentication() {

    }

    public RequestAuthentication(String loginId, String loginPwd, String fcmToken, String deviceType) {
        super();
        this.loginId = loginId;
        this.loginPwd = loginPwd;
        this.fcmToken = fcmToken;
        this.deviceType = deviceType;
    }
}
