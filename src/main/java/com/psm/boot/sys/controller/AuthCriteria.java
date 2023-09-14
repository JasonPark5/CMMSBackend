package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class AuthCriteria extends ParamModel {
	private String empNo;
	private String plantCd;
	private String sysAuthGrpId;
	private String deptCd;
	private String useFlag;
	private String defaultFlag;
	private String retireFlag;
	private String authType;
	private String authId;
	private String[] sysAuthGrpIds;
	private String deviceTypeCd;
	private String menuViewMethod;
}