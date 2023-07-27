package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderDailyPlanModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	private String workPlanId;
	private String workOrderNo;
	private String workPlanName;
	private String workPlanWorkId;
	private String workPlanWorkName;
	private String equipmentCd;
	private String equipmentNo;
	private String equipmentName;
	private String workOprTypeCd;
	private String workOprTypeName;
	private String workStartDt;
	private String workEndDt;
	private String workDtsStr;
	private String workpermitTypes;
	private String workRiskFactors;
	private String vendorCd;
	private String vendorName;
	private String vendorWorkerCnt;
	private String woWorkPlanStepCd;
	private String woWorkPlanStepName;
}
