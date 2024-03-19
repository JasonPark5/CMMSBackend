package com.psm.boot.sp.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class MaterialCriteria extends ParamModel {
	public String plantCd;
	public String materialCd;
	public String supplantMaterialCd;
	public String equipmentCd;
	public String vendorCd;
	public String materialInCd;
	public String materialOutCd;
	public String delFlag;
	public String conductId;
	public String conductItemId;

	public String [] conductDts;
	public String [] inoutDts;
	public String [] outDts;
	public String inoutType;
}
