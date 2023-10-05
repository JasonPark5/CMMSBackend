package com.psm.boot.kpi.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

@Data
public class KpiCriteria extends ParamModel {
	private String plantCd;
    private String useFlag;
    private String year;
    private String[] months;
}
