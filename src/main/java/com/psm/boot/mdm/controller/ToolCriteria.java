package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

@Data
public class ToolCriteria extends ParamModel {
	private String plantCd;
    private String toolId;
	private String useFlag;
}
