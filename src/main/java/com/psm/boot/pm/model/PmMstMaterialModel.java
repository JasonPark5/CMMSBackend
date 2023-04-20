package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class PmMstMaterialModel extends BaseModel {

	// PM 마스터 일련번호
	private String pmMstId;

	// 작업자재 일련번호
	private String materialCd;
	private String materialName;

	// 작업자재 용도
	private String materialDesc;

	// 단가
	private int unitPrice;

	// 수량
	private int unitEa;

	// 소계
	private int priceCost;
}
