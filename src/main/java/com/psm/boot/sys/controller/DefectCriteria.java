package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class DefectCriteria extends ParamModel {
	private String sysDefectId;
	private String sysMenuId;
	private String sysDefectCd;
	private String defectStatusCd;
}