package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class MenuLogModel extends BaseModel {
	// 로그번호 SEQ
	private String sysLogMenuId;

	// 메뉴ID
	private String sysMenuId;

	// 메뉴명
	private String menuNm;

	// 메뉴경로
	private String menuPath;

	// 메뉴URL
	private String url;

	private int cnt;

	// 메뉴 접근자id
	private String userId;

	// 메뉴 접근자
	private String userName;
	private String deptName;

	private String deviceType;
}