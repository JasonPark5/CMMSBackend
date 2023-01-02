package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 권한그룹별 메뉴
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class AuthMenuAddModel extends BaseModel {
	private String sysAuthGrpId;
	
	private String[] existMenu;

	private String[] newMenu;
}