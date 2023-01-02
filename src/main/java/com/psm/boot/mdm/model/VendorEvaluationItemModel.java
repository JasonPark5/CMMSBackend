package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class VendorEvaluationItemModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 평가항목 일련번호
	private String mdmVendorEvaluationItemId;

	// 평가항목 종류코드
	private String vendorEvaluationTypeCd;
	private String vendorEvaluationTypeName;

	// 평가항목명
	private String itemNm;

	// 배점
	private int scoring;

	// 평가기준
	private String evaluationCriteria;

	// 정렬순서
	private int orderNo;

	// 사용여부
	private String useFlag;
}
