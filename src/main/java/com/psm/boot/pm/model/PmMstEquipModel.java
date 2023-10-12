package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class PmMstEquipModel extends BaseModel {
	// PM마스터 일련번호
	private String pmMstId;

	// 대표설비여부
	private String mainEquipFlag;

	// 대상설비
	private String equipmentCd;
	private String equipmentName;
	private String equipmentTypeName;
	private String equipmentNo;
	private String equipmentNum;


	private Boolean disable;
}
