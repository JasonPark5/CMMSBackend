package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class LblCriteria extends ParamModel {

	// 마스터코드
	private String mstCd;

	// 라벨코드
	private String lblCd;
	
	// 사용여부
	private String useFlag;
}