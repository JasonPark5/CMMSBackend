package com.psm.boot.base.security.model.token;

import java.util.Date;

import lombok.Data;

@Data
public class UserTokenStore implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private String sysUserTokenStoreId;
    private String userId;
    private String refreshToken;
    private String accessToken;
    private Date updateDt;
    private String ipAddr;
    private String expiredTime;

    public UserTokenStore() {
    }

    public UserTokenStore(String userId, String refreshToken, String accessToken, String ipAddr, String expiredTime,
            Date updateDt) {
        this.userId = userId;
        this.refreshToken = refreshToken;
        this.accessToken = accessToken;
        this.ipAddr = ipAddr;
        this.expiredTime = expiredTime;
        this.updateDt = updateDt;
    }

    public UserTokenStore(String userId, String refreshToken, String accessToken, String ipAddr, String expiredTime) {
        super();
        this.userId = userId;
        this.refreshToken = refreshToken;
        this.accessToken = accessToken;
        this.ipAddr = ipAddr;
        this.expiredTime = expiredTime;
        this.updateDt = new Date();
    }

    public void updateInfo(UserTokenStore entity) {
        this.refreshToken = entity.getRefreshToken();
        this.accessToken = entity.getAccessToken();
        this.ipAddr = entity.getIpAddr();
        this.expiredTime = entity.getExpiredTime();
    }
}