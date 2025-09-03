package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.sys.model.CodeMstModel;
import lombok.Data;

import java.util.List;

@Data
public class EquipmentManageLogModel extends BaseModel {
	private String upCode;
	private String upCodeName;
	private String code;
	private String codeName;
	private String typeCd;
}
