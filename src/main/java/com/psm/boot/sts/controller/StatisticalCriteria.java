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
    private String plantCd;
    private String year;
    private String breakTypeCd;
	private String[] months = {"01","02","03","04","05","06","07","08","09","10","11","12"};
}
