package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class VendorModel extends BaseModel {
	// 업체코드
	private String vendorCd;

	// 업체명
	private String vendorName;

	// 업체분류 코드
	private String vendorClassCd;
	private String vendorClassName;

	// 업체유형 코드
	private String vendorTypeCd;
	private String vendorTypeName;

	// 본사주소
	private String address;

	// 사업자번호
	private String bizNo;

	// 담당부서 코드
	private String chargeDeptCd;

	// 대표 전화번호
	private String phoneNo;

	// 대표 이메일
	private String email;

	// 담당자명
	private String chargeName;

	// 대표자명
	private String representName;

	// 협력업체포탈 접속 여부
	private String portalConnFlag;

	// 포탈 ID
	private String portalId;

	// 포탈 P/W
	private String portalPw;

	// 사용여부
	private String useFlag;

	// 관련사업장
	private String plantCds;
	private String plantNames;
}
