package com.psm.boot.wod.controller;

import com.psm.boot.base.model.ParamModel;

import com.psm.boot.wod.model.WorkOrderPlanModel;
import com.psm.boot.wod.model.WorkOrderPlanWorkModel;
import lombok.Data;

import java.util.List;

@Data
public class WorkOrderCriteria extends ParamModel {
	public String plantCd;
	public String workPlanId;
	public String workResultId;
	public String workPlanWorkId;
	public String workResultWorkId;
	public String breakdownResultTypeCd;
	public String workDeptCd;
	public String woRequestId;
	public String equipmentCd;
	public String funcLocationCd;
	public String costCenterCd;
	public String woWorkReqStepCd;
	public String[] requestDts;
	public String[] plantDts;
	public String[] workDts;
	public String[] workMonths;
	public String[] resultDts;
	public String wodWorkPlanStepId;
	public String woWorkPlanStepCd;
	public String materialCd;
	public String vendorCd;
	public String workerId;
	public String wodWorkPlanToolId;
	public String reqDeptCd;
	public String workResultBreakdownId;
	public String userId;
	public String workResultDailyId;
	public String checkDate;
	public String workDt;
	public String detailFlag;
	public String breakdownStartDt;
	public String breakdownStartTime;
	public String mainFlag;
	public String pmFlag;
	public String dailyCheckId;
	public String minEquipmentCheckId;
	public String workPlanWorkerId;
	public String workResultWorkerId;
	public String isMobile;
	public String[] workList;
	public String woWorkTypeCd;
	public String[] deptCds;
	public List<String> days;
}
