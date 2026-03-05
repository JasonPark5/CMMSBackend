package com.psm.boot.sp.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class MaterialInOutMode extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 정비자재 일련번호
	private String materialCd;
	private String materialNo;
	private String materialName;
	private String materialUnitName;

	private String inoutType;
	// 입고일
	private String inoutDt;

	private String equipmentName;

	// 입고수량
	private float inoutStock;
	// 현재 재고량
	private long realStock;
}
