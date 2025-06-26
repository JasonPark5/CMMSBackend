package com.psm.boot.sp.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class MaterialInModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 정비자재 입고이력 일련번호
	private String materialInCd;

	// 정비자재 일련번호
	private String materialCd;
	private String materialName;

	// 입고일
	private String inDt;

	// 공급업체
	private String vendorCd;
	private String vendorName;

	private String remark;

	// 입고수량
	private float inStock;

	// 단가
	private float inUnitPrice;

	// 총 비용
	private float inTotalPrice;
}
