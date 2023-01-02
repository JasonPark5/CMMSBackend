package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanWorkerSwsModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	private String jobKindCd;
	private String jobKindName;
	private String jobKindGradeCd;
	private String jobKindGradeName;

	// 예상 소요시간
	private String termTm;
}
