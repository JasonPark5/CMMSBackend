package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentMaterialModel extends BaseModel {
	// 설비코드일련번호
	private String equipmentCd;

	// 정비자재 일련번호
	private String materialCd;
	private String materialName;

	// 자재 단위
	private String materialUnitCd;
	private String materialUnitName;

	// 자재 규격
	private String materialStandard;

	// 자재 재질
	private String materialQuality;

	// 대표단가
	private int price;

	// 제조사
	private String vendorCd;
	private String vendorName;
}
