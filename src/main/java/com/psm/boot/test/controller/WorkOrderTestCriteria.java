package com.psm.boot.test.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

import java.util.List;

@Data
public class WorkOrderTestCriteria extends ParamModel {
    public String plantCd;
    public String[] woPlanDateRange;
    public String requestDeptCd;
    public String woIssueDeptCd;
    public String woWorkPlanStepCd;
    public String pmFlag;
    public String workPlanId;
    public String equipmentCd;
    public String workPlanWorkerId;
    public String detailFlag;
    public String workPlanWorkId;
    public String workResultDailyId;
    public String workResultId;
    public String workResultWorkId;
    public String breakdownResultTypeCd;
    public String workDeptCd;
    public String woRequestId;
    public String funcLocationCd;
    public String costCenterCd;
    public String woWorkReqStepCd;
    public String[] requestDts;
    public String[] plantDts;
    public String[] workDts;
    public String[] workMonths;
    public String[] resultDts;
    public String wodWorkPlanStepId;
    public String materialCd;
    public String vendorCd;
    public String workerId;
    public String wodWorkPlanToolId;
    public String reqDeptCd;
    public String workResultBreakdownId;
    public String userId;
    public String checkDate;
    public String workDt;
    public String breakdownStartDt;
    public String breakdownStartTime;
    public String mainFlag;
    public String dailyCheckId;
    public String minEquipmentCheckId;
    public String workResultWorkerId;
    public String isMobile;
    public String[] workList;
    public String woWorkTypeCd;
    public String[] deptCds;
    public List<String> days;
}
