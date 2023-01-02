package com.psm.boot.sp.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class MaterialOutModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 정비자재 출고이력 일련번호
	private String materialOutCd;

	// 정비자재 일련번호
	private String materialCd;
	private String materialName;

	// 출고일
	private String outDt;

	// WO 코드
	private String workOrderCd;
	private String workOrderName;

	// 출고수량
	private float outStock;
}
