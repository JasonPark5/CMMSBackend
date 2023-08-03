package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderResultEquipModel extends BaseModel {
	// 작업결과 일련번호
	private String workResultId;

	private String mainEquipFlag;
    private Boolean disable;
	// 대상 설비
	private String equipmentCd;
	private String equipmentNo;
	private String equipmentNum;
	private String equipmentName;

	// 기능위치
	private String funcLocationCd;
	private String funcLocationName;
}
