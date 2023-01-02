package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 부서사용자별 사업장권한
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class AuthPlantModel extends BaseModel {
	// 사용자부서구분 U:사용자,D:부서
	private String authType;

	// 사용자부서코드
	private String empNo;
	private String authId;
	private String userName;

	private String deptCd;
	private String deptName;


	// 사업장코드
	private String plantCd;
	private String plantName;

	private String plantCds;
}