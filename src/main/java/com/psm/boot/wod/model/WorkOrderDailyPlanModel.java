package com.psm.boot.wod.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderDailyPlanModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	private String workPlanId;
	private String workResultId;
	private String workOrderNo;
	private String workPlanName;
	private String workPlanWorkId;
	private String workResultWorkId;
	private String workResultWorkName;
	private String workDt;
	private int sortOrder;
	private String equipmentName;
	private String workOprTypeCd;
	private String workOprTypeName;
	private String workHolidayFlag;
	private String workResultDailyId;
	private String workContent;
	private String workpermitTypes;
	private String workpermitTypesName;
	private String sopWorkPermitId;
	private String permitNo;
	private String permitTypeCd;
	
	private String workRiskFactors;
	private String workRiskFactorsName;
	private String workDeptCd;
	private String workDeptName;
	private String vendorCd;
	private String vendorName;
	private String vendorWorkerCnt;
	private String workEndFlag;
	private String workEndFlagName;
	private String woWorkPlanStepCd;
	private String woRequestId;
	private List<WorkOrderResultInnerWorkerDailyModel> userLists;
}
