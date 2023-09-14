package com.psm.boot.wod.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class WorkRequestCriteria extends ParamModel {
	public String plantCd;
	public String woRequestId;
	public String reqDeptCd;
	public String workDeptCd;
	public String workTypeCd;
	public String equipmentCd;
	public String funcLocationCd;
	public String requestUserId;
	public String woWorkReqStepCd;
	public String dailyCheckId;
	public String minEquipmentCheckId;
	public String[] requestDts;
}
