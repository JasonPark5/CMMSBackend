package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class HazardFactorModel extends BaseModel {
	// 유해위험요인 일련번호
	private String mdmHazardFactorsId;

	// 유해위험요인 코드
	private String hazardFactorCd;

	// 유해위험요인 명
	private String hazardFactorNm;

	// 유해위험분류 코드-공통코드
	private String hazardFactorTypeCd;

	// 유해위험요인 설명
	private String hazardFactorDesc;

	// 관련법규-수기 입력
	private String relatedLaws;

	// 사용여부
	private String useFlag;
}
