package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SopChemModel extends BaseModel {
	// SOP 관련 화학자재 일련번호
	private String mdmSopChemCd;

	// 안전작업 표준 일련번호
	private String mdmSopId;

	// 화학자재코드
	private String mdmChemMaterialId;
	private String materialName;
}
