package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderResultMaintanenceCostModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 작업결과 일련번호
	private String workResultId;

	// 작업계획 일련번호
	private String workPlanId;

	// 작업지시번호
	private String workOrderNo;

	// 작업명
	private String workPlanName;

	// 작업부서
	private String workDeptCd;
	private String workDeptName;
	private String woDeptName;
	private String equipmentTypeName;

	// 대상 설비
	private String equipmentCd;
	private String equipmentNo;
	private String equipmentName;

	// 기능위치
	private String funcLocationCd;
	private String funcLocationName;
	private String resultDtsStr;
	private String workEndDt;

	private String priceCostMaterial;
	private String priceCostService;
	private String costCenterName;
	private String totalCost;
	
	private String woWorkPlanStepCd;

    private String woWorkTypeCd;
    private String woWorkTypeName;
	
	private String calculatePercent;
	
	private String calculateCost;
}
