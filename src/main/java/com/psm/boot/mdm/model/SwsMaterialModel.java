package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsMaterialModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSwsId;

	// 작업자재 일련번호
	private String materialCd;
	private String materialName;

	// 작업자재 용도
	private String materialDesc;
	private String materialUnitName;

	// 안전재고량
	private float safetyStock;

	// 현재재고량
	private float realStock;

	// 재주문점(ROP)
	private float ropStock;
}
