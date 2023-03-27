package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanCalendarModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 작업지시번호
	private String workPlanId;
	private String workOrderNo;

	// 작업명
	private String workPlanName;
	private String title;
	private String icon;
	private String color;

	// 작업부서
	private String workDeptCd;
	private String workDeptName;

	// 작업요청 일련번호
	private String woRequestId;

	// 작업 유형코드
	private String woWorkTypeCd;
	private String woWorkTypeName;

	// 대상 설비
	private String equipmentCd;
	private String equipmentName;

	// 기능위치
	private String funcLocationCd;
	private String funcLocationName;

	// 작업진행 상태
	private String woWorkPlanStepCd;
	private String woWorkPlanStepName;
	private String planStartDt;
	private String start;
	private String end;
}
