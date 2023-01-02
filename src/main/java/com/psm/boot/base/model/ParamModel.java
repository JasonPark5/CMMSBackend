package com.psm.boot.base.model;

import lombok.Data;

@Data
public class ParamModel {
	// 다국어용 언어구분
	private String lang;
	
	private String defaultVendorCd;
    
	private String[] plantCdList;
}
