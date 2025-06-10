package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

@Data
public class MenuLogCriteria extends ParamModel {
    private String plantCd;
    private String deviceType;
    private String userId;
	private String[] period;
}