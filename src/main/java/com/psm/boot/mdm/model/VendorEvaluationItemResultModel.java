package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class VendorEvaluationItemResultModel extends BaseModel {
	// 업체평가 일련번호
	private String mdmVendorEvaluationId;

	// 평가항목 일련번호
	private String mdmVendorEvaluationItemId;

	// 평가항목 종류코드
	private String vendorEvaluationTypeCd;
	private String vendorEvaluationTypeName;

	// 평가항목명
	private String itemNm;

	// 배점
	private int scoring;

	// 평가점수
	private int evaluationScore;

	// 평가기준
	private String evaluationCriteria;

	// 비고
	private String remarks;
}
