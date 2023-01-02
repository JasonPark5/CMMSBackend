package com.psm.boot.main.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class MainMobileCriteria extends ParamModel {
	private String plantCd;
	private String userId;
	private String deptCd;
	private String month;
	private String startDate;
	private String endDate;
}