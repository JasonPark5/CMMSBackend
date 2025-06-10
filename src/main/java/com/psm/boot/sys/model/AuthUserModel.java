package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 권한그룹별 사용자
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class AuthUserModel extends BaseModel {
	// 권한코드 SEQ
	private String sysAuthGrpId;

	private String plantCd;
	private String plantName;
	
	private String deptCd;
	private String deptName;

	// USER ID
	private String empNo;
	private String userId;
	private String userName;

	private String deviceTypeCd;
}