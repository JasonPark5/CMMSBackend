package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class CostCenterCriteria extends ParamModel {
	private String plantCd;
    private String costCenterCd;
	private String maintenanceFlag;
	private String purchaseFlag;
	private String useFlag;
}
