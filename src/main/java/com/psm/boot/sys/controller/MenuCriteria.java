package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class MenuCriteria extends ParamModel {	
	// 사용여부
	private String useFlag;

	private String sysMenuId;
	
	private String deviceTypeCd;
}