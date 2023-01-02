package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanStepModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	// 작업계획 작업절차일련번호
	private String wodWorkPlanStepId;

	// 작업절차
	private String mdmSwsStepName;

	// 작업상세
	private String contents;

	// 예상 소요시간
	private String termTm;

	// 작업절차 순서
	private int sortOrder;
}
