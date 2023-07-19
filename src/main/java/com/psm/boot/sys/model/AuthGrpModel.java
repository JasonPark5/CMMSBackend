package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 권한그룹
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class AuthGrpModel extends BaseModel {
	// 권한코드 SEQ
	private String sysAuthGrpId;

	// 권한명
	private String sysAuthGrpName;

	// 권한 설명
	private String remark;

	// 사용여부
	private String useFlag;

	// 사용자기본권한여부
	private String defaultFlag;

	private String dashboardId;
	private String dashboardName;
	private int dashboardOrder;

	private String deviceTypeCd;
}