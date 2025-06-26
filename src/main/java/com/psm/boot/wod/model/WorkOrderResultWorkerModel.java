package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class WorkOrderResultWorkerModel extends BaseModel {
	// 작업지시번호
	private String workResultId;
	private String workPlanId;

	// 작업계획일련번호
	private String workResultWorkId;

	private String woWorkPlanStepCd;

	// 작업자 일련번호
	private String workResultWorkerId;
	private String workPlanWorkerId;

	private String workResultName;

	// 작업자
	private String workerName;

	// 작업자 일련번호
	private String skillName;

	private String workDate;
	private String workTime;

	private String workResultDailyId;

	private String workOprTypeName;
	private String workResultWorkName;
	private String sortOrder;
	private String workDtsStr;
	private String workStartDt;
	private String workEndDt;

	private String deptCd;
	private String deptName;

	private List<WorkOrderResultWorkerDailyModel> dailyList;
}
