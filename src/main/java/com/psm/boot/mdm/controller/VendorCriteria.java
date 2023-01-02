package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class VendorCriteria extends ParamModel {
    public String vendorCd;
    public String vendorName;
    public String vendorClassCd;
    public String vendorTypeCd;
    public String plantCd;
    public String vendorEvaluationTypeCd;
    public String useFlag;

	private String mdmVendorEvaluationId;
	// 평가시작일
	private String evaluationStartDate;
	// 평가종료일
	private String evaluationEndDate;

	private String[] evalTerms;
	// 평가등급
    public String evaluationGradeCd;
	private String vendorEvaluationKindCd;
}
