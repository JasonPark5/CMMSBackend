package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentSpecModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	private String equipmentSpecId;
	private int sortOrder;
	
	private String item;
	private String itemDesc;
	private String itemValue;
	private String itemUnit;

	private String equipmentCd;
	private String equipmentName;

	private String dataType;
}
