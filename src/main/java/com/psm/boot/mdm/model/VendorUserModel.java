package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class VendorUserModel extends BaseModel {
	private String id;
	// 업체코드
	private String vendorCd;
	private String vendorName;

	// 직원 일련번호
	private String vendorUserCd;

	// 성명
	private String personName;

	// 생년월일
	private String birthDate;

	// 성별 코드
	private String sexCd;
	private String sexName;

	// 직책명
	private String jobName;

	// 비고
	private String remarks;

	// 일용직여부
	private String dailyEmployFlag;

	// 근무기간(from)
	private String employStartDate;

	// 근무기간(to)
	private String employEndDate;

	// 산업안전교육 이수여부
	private String industrySafetyEdcationFlag;

	// 건설안전교육 이수여부
	private String constructionSafetyEdcationFlag;
}
