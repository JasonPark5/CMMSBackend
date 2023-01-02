package com.psm.boot.sop.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class CheckItemCriteria extends ParamModel {	
	// 사업장 코드
	private String plantCd;

	// 일반/화기 + 보충작업
	private String sopWorkTypeCd;
	
	// 사용여부
	private String useFlag;
}