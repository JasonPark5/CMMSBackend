package com.psm.boot.sop.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class GasCriteria extends ParamModel {	
	// 가스번호
	private String sopGasId;
	
	// 사업장 코드
	private String plantCd;
	
	// 사용여부
	private String useFlag;

	// 가스농도 허가서/작업구분
	private String sopWorkTypeCd;
	
	public GasCriteria() {
		super();
	}
	
	public GasCriteria(String plantCd) {
		super();
		this.plantCd = plantCd;
	}
}