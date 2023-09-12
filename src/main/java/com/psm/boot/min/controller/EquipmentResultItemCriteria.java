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
	private String equipmentCd;

	public EquipmentResultItemCriteria() {
	}
}