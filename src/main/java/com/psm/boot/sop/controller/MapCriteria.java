package com.psm.boot.sop.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class MapCriteria extends ParamModel {	
	// 지도 일련번호
	private String sopMapId;
	
	// 사업장 코드
	private String plantCd;
	
	// 사용여부
	private String useFlag;
	
	// 지도를 가지고 있는 데이터
	private String haveMap;
}