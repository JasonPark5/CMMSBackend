package com.psm.boot.pm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class PmMstCriteria extends ParamModel {
	public String plantCd;
	public String workDeptCd;
	public String pmMstId;
	public String equipmentCd;
	public String recommDt;
	public String recommMonth;
	public String recommDay;
	public String pmWorkPlanStepId;
	public String materialCd;
	public String vendorCd;
	public String workerId;
	public String pmWorkPlanToolId;
	public String reqDeptCd;
	public String useFlag;
}
