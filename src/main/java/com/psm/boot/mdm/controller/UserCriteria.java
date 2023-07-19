package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class UserCriteria extends ParamModel {

    public String userId;
    public String empNo;
    public String userName;
    public String loginId;
    public String deptCd;
    public String deptNm;
    public String plantCd;
    public String plantNm;
    public String jobCd;
    public String jobName;
    public String spotCd;
    public String spotName;
    public String retireFlag;
    public String checkupCycleCd;
    public String birthDate;
    public String[] jobKindCds;
    public String deviceTypeCd;

    public UserCriteria() {
    }
    public UserCriteria(String userId) {
    	super();
    	this.userId = userId;
    }
}
