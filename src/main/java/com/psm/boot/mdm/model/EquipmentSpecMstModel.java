package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class EquipmentSpecMstModel extends BaseModel {
	// 설비특성ID
	private String equipmentSpecMasterId;

	// 사업장코드
	private String plantCd;
	private String plantName;

	// 항목
	private String item;

	// 항목설명
	private String itemDesc;

	// 값
	private String itemValue;

	// 단위
	private String itemUnit;

	// 사용여부
	private String useFlag;

	// 세부항목순번
	private int sortOrder;
}
