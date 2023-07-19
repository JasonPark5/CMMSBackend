package com.psm.boot.base.security.model;

import com.psm.boot.base.security.util.DateUtil;

import lombok.Data;

@Data
public class LoginLog implements java.io.Serializable {

    private static final long serialVersionUID = 8251970890786802045L;

    private String sysLoginLogId;
    private String loginType;
	private String connUserId;
    private String connUserNm;
    private String connUserToken;
    private boolean connErrorYn = false;
    private String connErrorMsg;
    private String connIp;
    private String insertDt;
    private String logoutDt;
    private String plantNm;
    private String deptNm;
    private String deviceType;

    public LoginLog() {
    }

    public LoginLog(String loginType, boolean connErrorYn, String insertDt) {
        this.loginType = loginType;
        this.connErrorYn = connErrorYn;
        this.insertDt = insertDt;
    }

    public LoginLog(String loginType, String connUserId, String connUserNm, String connUserToken, boolean connErrorYn, String connErrorMsg, String connIp, String insertDt) {
        this.loginType = loginType;
        this.connUserId = connUserId;
        this.connUserNm = connUserNm;
        this.connUserToken = connUserToken;
        this.connErrorYn = connErrorYn;
        this.connErrorMsg = connErrorMsg;
        this.connIp = connIp;
        this.insertDt = insertDt;
    }

    public LoginLog(String loginType, String connUserId, String connUserNm, String connUserToken, boolean connErrorYn, String connErrorMsg, String connIp, String insertDt, String deviceType) {
        this.loginType = loginType;
        this.connUserId = connUserId;
        this.connUserNm = connUserNm;
        this.connUserToken = connUserToken;
        this.connErrorYn = connErrorYn;
        this.connErrorMsg = connErrorMsg;
        this.connIp = connIp;
        this.deviceType = deviceType;
        this.insertDt = DateUtil.currentTimeStamp().toString();
    }
}