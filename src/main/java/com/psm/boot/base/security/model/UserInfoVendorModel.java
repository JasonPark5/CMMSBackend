package com.psm.boot.base.security.model;

import lombok.Data;

@Data
public class UserInfoVendorModel {
	// 업체코드
	private String vendorCd;
	private String vendorName;

	// 업체분류 코드
	private String vendorClassCd;
	private String vendorClassName;

	// 업체유형 코드
	private String vendorTypeCd;
	private String vendorTypeName;

	// 관련사업장
	private String plantCds;
	private String plantNames;

	// 사용여부
	private String useFlag;
}
