package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanInnerWorkerModel extends BaseModel {
	private String workPlanId;
	// 작업계획 일련번호
	private String workPlanWorkId;

	// 내부작업자
	private String workUserId;
	private String workUserName;
	private String workDeptCd;
	private String workDeptName;
}
