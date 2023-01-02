package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderResultWorkerModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	private String deptCd;
	private String deptName;
	// 작업자 사번
	private String workerId;
	private String workerName;
	private String jobKindName;
	private String jobKindGradeName;

	// 작업일
	private String termDt;

	// 시작시간
	private String termStartTm;

	// 종료시간
	private String termEndTm;
}
