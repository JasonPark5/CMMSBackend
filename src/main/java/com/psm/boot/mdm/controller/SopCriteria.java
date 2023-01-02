package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class SopCriteria extends ParamModel {
    public String plantCd;
    public String mdmSopId;
    public String subProcessCd;
    public String sopName;
    public String sopNo;
    public String jobStepNo;
    public String jobStepId;
    public String jobStepName;
    public String equipMachineCd;
    public String mdmHazardFactorsId;
    public String useFlag;
    public String sopStepHazardFactorId;
	public String groupId;
	private String mdmSopMmCd;
	private String mdmSopChemCd;
	private String equipMachineTypeCd;
}
