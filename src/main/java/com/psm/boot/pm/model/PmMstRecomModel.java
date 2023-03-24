package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class PmMstRecomModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	private String equipmentCd;
	private String equipmentName;
	private String checkItemName;
	private String checkStandard;
	private String checkItemPartName;
	private String gaugeWarnUcl;
	private String gaugeWarnLcl;
	private String gaugeExecUcl;
	private String gaugeExecLcl;
	private String daydata;
	private String recommDate;
}
