package com.psm.boot.main.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class MainCriteria extends ParamModel {
	// 사업장코드
	private String plantCd;
}