package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class LawModel extends BaseModel {
	// 시행일 법령 번호
	private String mdmLawId;

	// 법령일련번호
	private String lawSerialNum;

	// 현행연혁코드
	private String curHistroyCode;

	// 법령명한글
	private String lawNameKor;

	// 법령약칭명
	private String lawNameAbb;

	// 법령ID
	private String lawId;

	// 공포일자
	private String promulgationDate;

	// 공포번호
	private String promulgationNum;

	// 제개정구분명
	private String revisiontypename;

	// 소관부처코드
	private String competentMinistriesCode;

	// 소관부처명
	private String competentMinistriesName;

	// 법령구분명
	private String lawClassName;

	// 시행일자
	private String enforcementDate;

	// 자법타법여부
	private String lawTypeFlag;

	// 법령상세링크
	private String lawLink;
}
