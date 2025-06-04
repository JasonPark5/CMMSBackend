package com.psm.boot.sts.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class StatisticalCriteria extends ParamModel {
   	private String equipmentCd;
   	private String equipmentTypeCd;
   	private String deptCd;
   	private String funcLocationCd;
   	private String managementDepts;
    private String plantCd;
    private String year;
    private String breakTypeCd;
    private String isMain;
	private String[] yearMonths = {"01","02","03","04","05","06","07","08","09","10","11","12"};

	private String[] months;

	private String startYmd;
	private String endYmd;
	private String equipmentType;
	
	private String useFlag;
}
