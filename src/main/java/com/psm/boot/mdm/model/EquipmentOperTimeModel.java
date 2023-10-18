package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.sys.model.CodeMstModel;
import lombok.Data;

import java.util.List;

@Data
public class EquipmentOperTimeModel extends BaseModel {

	private String equipmentCd;

	private String operationStartDate;
	private String endDate;

	// 경과시간
	private String lapseTime;

	// 총 가동시간
	private String operationSumTime;

	// 가동률
	private String operationPercent;
}
