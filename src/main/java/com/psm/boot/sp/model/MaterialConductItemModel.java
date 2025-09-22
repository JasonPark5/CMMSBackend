package com.psm.boot.sp.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class MaterialConductItemModel extends BaseModel {
	// 실사 일련번호
	private String conductId;
	// 정비자재 실사자재일련번호
	private String conductItemId;

	// 정비자재 일련번호
	private String materialCd;
	private String materialNo;
	private String materialName;

	// 실사일
	private String conductDt;

	// 실사재고량
	private Long conductStock;

	// 재고량계산용 수량
	private Long calcStock;

	// 자재 단위
	private String materialUnitName;

	// 자재 규격
	private String materialStandard;

	// 자재 재질
	private String materialQuality;

	// 비고
	private String remark;

	// 안전재고량
	private float safetyStock;

	// 현재재고량
	private float realStock;

	// 재주문점(ROP)
	private float ropStock;
}
