package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class WorkOrderPlanWorkerModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	// 작업계획일련번호
	private String workPlanWorkId;

	// 작업자 일련번호
	private String workPlanWorkerId;

	// 작업자
	private String workerName;

	// 작업자 일련번호
	private String skillName;

	private String workOprTypeName;
	private String workPlanWorkName;
	private String sortOrder;
	private String workDtsStr;
	private String workStartDt;
	private String workEndDt;

	private String workDate;
	private String workTime;
	private String workTotalTime;
	private String workPlanDailyId;

	private String deptCd;
	private String deptName;

	private List<WorkOrderPlanWorkerDailyModel> dailyList;
}
