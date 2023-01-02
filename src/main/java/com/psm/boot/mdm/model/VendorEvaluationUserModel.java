package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class VendorEvaluationUserModel extends BaseModel {
	// 업체평가 일련번호
	private String mdmVendorEvaluationId;

	// 평가항목 종류코드
	private String vendorEvaluationTypeCd;

	// 평가자구분명
	private String evaluationUserTitle;

	// 평가자 ID
	private String evaluationUserId;
	private String evaluationUserName;

	private int sortOrder;
}
