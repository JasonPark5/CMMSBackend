package com.psm.boot.min.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class EquipmentCausePreventionCriteria extends ParamModel {

	private String equipmentCd;
	private String minEquipmentCheckId;

	public EquipmentCausePreventionCriteria(String equipmentCd, String minEquipmentCheckId) {
		super();
		this.equipmentCd = equipmentCd;
		this.minEquipmentCheckId = minEquipmentCheckId;
	}
	public EquipmentCausePreventionCriteria(String minEquipmentCheckId) {
		super();
		this.minEquipmentCheckId = minEquipmentCheckId;
	}

	public EquipmentCausePreventionCriteria() {
	}
}