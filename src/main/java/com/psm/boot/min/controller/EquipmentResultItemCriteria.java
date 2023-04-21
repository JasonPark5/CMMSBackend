package com.psm.boot.min.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class EquipmentResultItemCriteria extends ParamModel {

	private String equipmentCheckKindCd;
	private String equipmentTypeCd;
	private String minEquipmentCheckId;
	private String imprFlag;

	public EquipmentResultItemCriteria(String equipmentCheckKindCd, String equipmentTypeCd) {
		super();
		this.equipmentCheckKindCd = equipmentCheckKindCd;
		this.equipmentTypeCd = equipmentTypeCd;
	}

	public EquipmentResultItemCriteria(String minEquipmentCheckId) {
		super();
		this.minEquipmentCheckId = minEquipmentCheckId;
	}

	public EquipmentResultItemCriteria() {
	}
}