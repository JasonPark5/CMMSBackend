package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class DeptModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	
	// 사업장명
	private String plantName;

	// 부서코드 시퀀스 또는 인터페이스
	private String deptCd;

	// 부서명
	private String deptName;

	// 상위부서 코드
	private String upDeptCd;
	private String upDeptName;

	// 부서레벨
	private int deptLvl;

	// 순번
	private int sortOrder;
	
	// 사용여부
	private String useFlag;
}
