package com.psm.boot.min.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

@Data
public class DailyCriteria extends ParamModel {

	private String plantCd;
	private String dailyCheckId;
	private String dailyCheckResultId;
	private String processCd;
	private String funcLocationCd;
	private String startYmd;
	private String endYmd;
	private String month;
	private String checkStatusCd;
	private String equipmentTypeCd;
	private String equipmentCd;
	private String utilityFlag;
	private String[] equipList;
	private String colKey;
	private String cbmFlag;
}