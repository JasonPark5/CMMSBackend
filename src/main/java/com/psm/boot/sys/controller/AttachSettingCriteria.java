package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class AttachSettingCriteria extends ParamModel {
	// 업무구분명
	private String taskClassCd;

	// 업무구분설명
	private String taskClassDesc;

	// 사용여부
	private String useFlag;
}