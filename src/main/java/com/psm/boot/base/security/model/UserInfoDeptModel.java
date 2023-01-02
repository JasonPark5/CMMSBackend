package com.psm.boot.base.security.model;

import lombok.Data;

@Data
public class UserInfoDeptModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 부서코드 시퀀스 또는 인터페이스
	private String deptCd;
	private String deptName;

	// 상위부서 코드
	private String upDeptCd;
	private int deptLvl;

	// 순번
	private int sortOrder;
	
	// 사용여부
	private String useFlag;
}
