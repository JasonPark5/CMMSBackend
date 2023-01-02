package com.psm.boot.common.model;

import lombok.Data;

@Data
public class LogModel {

    private String sysComLogId;
    private String logClassCd;
    private String logInfo;
    private String statusCd;
    private String queryString;
    private String cause;
    private String causeMessage;
    private String regDt;

    public LogModel(String logClassCd, String logInfo, String statusCd, String queryString, String cause, String regDt) {
        this.logClassCd = logClassCd;
        this.logInfo = logInfo;
        this.statusCd = statusCd;
        this.queryString = queryString;
        this.cause = cause;
        this.regDt = regDt;
    }

    public LogModel(String logClassCd, String logInfo, String statusCd, String queryString, String cause, String causeMessage, String regDt) {
        this.logClassCd = logClassCd;
        this.logInfo = logInfo;
        this.statusCd = statusCd;
        this.queryString = queryString;
        this.cause = cause;
        this.causeMessage = causeMessage;
        this.regDt = regDt;
    }
}
