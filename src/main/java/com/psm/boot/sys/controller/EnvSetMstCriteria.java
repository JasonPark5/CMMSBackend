package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class EnvSetMstCriteria extends ParamModel {
	private String envCd;
	private String useFlag;
}