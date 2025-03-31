package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class EquipmentBomCriteria extends ParamModel {
	// 설비번호
	public String equipmentCd;
	public String equipmentBomCd;
	// BOM 구분
	public String equipmentBomTypeCd;
	// 사용여부
	public String useFlag;
	public String[] equipmentCds;
	
	public String plantCd;
}
