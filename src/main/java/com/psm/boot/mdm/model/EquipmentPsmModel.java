package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentPsmModel extends BaseModel {
	private String pid;
	private String pname;
	private String ptype;
}
