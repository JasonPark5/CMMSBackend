package com.psm.boot.mdm.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class VendorEvaluationModel extends BaseModel {
	// 업체평가 일련번호
	private String mdmVendorEvaluationId;

	// 업체코드
	private String vendorCd;
	private String vendorName;

	// 사업장코드
	private String plantCd;
	private String plantName;
	
	private String vendorEvaluationKindCd;
	private String vendorEvaluationKindName;

	// 평가시작일
	private String evaluationStartDate;

	// 평가종료일
	private String evaluationEndDate;
	
	private String[] evaluationPeriod;
	
	private String evaluationDate;

	// 평가 년도
	private String evaluationYear;

	// 평점
	private int score;

	// 총점
	private int totalScore;

	// 평가등급
	private String evaluationGradeCd;
	private String evaluationGradeName;

	// 비고
	private String remarks;

	// 결재완료 후 평가완료 처리
	private String evaluationCompleteFlag;
}
