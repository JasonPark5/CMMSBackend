package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class PmMstStepModel extends BaseModel {

	// PM 마스터 일련번호
	private String pmMstId;

	// 작업계획 작업절차일련번호
	private String pmWorkPlanStepId;

	// 작업절차
	private String mdmSwsStepName;

	// 작업상세
	private String contents;

	// 예상 소요시간
	private String termTm;

	// 작업절차 순서
	private int sortOrder;
}
