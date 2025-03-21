package com.psm.boot.sys.model;

import lombok.Data;

@Data
public class MenuModel {
	// 메뉴 SEQ
	private String sysMenuId;

	// 상위메뉴 ID
	private String upMenuId;

	// 메뉴명
	private String menuNm;

	// 메뉴명(영어)
	private String menuNmEn;

	// 메뉴명(일본어)
	private String menuNmJa;

	// 메뉴명(중국어-간체)
	private String menuNmZhCn;

	// 메뉴명(중국어-번체)
	private String menuNmZhTw;

	// 메뉴 레벨
	private int menuLvl;

	// URL
	private String url;

	// color
	private String menuColor;

	// icon
	private String menuIcon;

	// 정렬순서
	private int sortOrder;

	// 사용여부
	private String useFlag;
	private String manualFlag;

	private String dashboardFlag;

	private String deviceTypeCd;

	private String systemFlag;

	private String explanFlag;
	
	public MenuModel() {
		super();
	}
	
	public MenuModel(String sysMenuId) {
		super();
		this.sysMenuId = sysMenuId;
	}
	
}
