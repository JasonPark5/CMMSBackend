package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class UserMenuCriteria extends ParamModel {	
	private String empNo;
	private String deviceTypeCd;

    public UserMenuCriteria() {
    }
    public UserMenuCriteria(String empNo, String deviceTypeCd) {
    	super();
    	this.empNo = empNo;
    	this.deviceTypeCd = deviceTypeCd;
    }
}