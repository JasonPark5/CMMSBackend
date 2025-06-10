package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 권한그룹별 부서
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class AuthDeptModel extends BaseModel {
	// 권한코드 SEQ
	private String sysAuthGrpId;

	private String plantCd;
	private String plantName;

	// 부서코드
	private String deptCd;
	private String deptName;
	private String upDeptCd;

	private String deviceTypeCd;
}