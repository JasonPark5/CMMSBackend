package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class BatchSettingCriteria extends ParamModel {
	// 배치아이디
	private String batchId;

	// 배치 클래스명
	private String batchClassName;
	
	// 사용여부
	private String useFlag;
}