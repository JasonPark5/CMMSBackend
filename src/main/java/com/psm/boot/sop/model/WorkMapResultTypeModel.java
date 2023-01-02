package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkMapResultTypeModel extends BaseModel {
	// 작업위치 번호
	private String sopMapResultId;

	// 허가서 구분 + 보충작업 구분
	private String sopWorkTypeCd;
	
	// 허가서 구분 + 보충작업 구분
	private String sopWorkTypeName;
	
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 작업개요
	private String workSummary;
	
	// 진행단계명
	private String swpStepName;
}
