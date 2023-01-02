package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class FuncLocationCriteria extends ParamModel {
	// 사업장코드
    public String plantCd;

	// 기능위치 코드
    public String funcLocationCd;
    public String upFuncLocationCd;
	// 사용여부
	private String useFlag;
}
