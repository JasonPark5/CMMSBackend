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
	private String[] months;

	private String startYmd;
	 private String endYmd;
	 private String equipmentType;
}
