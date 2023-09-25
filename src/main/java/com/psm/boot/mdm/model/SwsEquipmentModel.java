package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsEquipmentModel extends BaseModel {
	// 작업계획 일련번호
	private String mdmSwsId;

	// 대표설비여부
	private String mainEquipFlag;

	// 작업관련 설비
	private String equipmentCd;
	private String equipmentName;
	private String equipmentTypeName;
	private String equipmentNo;
	private String equipmentNum;

	private Boolean disable;
}
