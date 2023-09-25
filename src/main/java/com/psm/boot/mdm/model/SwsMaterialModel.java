package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsMaterialModel extends BaseModel {
	// 작업지시번호
	private String mdmSwsId;

	// 작업계획일련번호
	private String mdmSwsWorkId;

	// 작업자재 일련번호
	private String materialCd;
	private String materialNo;
	private String materialName;

	// 작업자재 용도
	private String materialDesc;
	private String materialUnitName;

	// 단가
	private int unitPrice;

	// 수량
	private int unitEa;

	// 소계
	private int priceCost;
}
