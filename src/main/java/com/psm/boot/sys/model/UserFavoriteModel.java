package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 사용자 즐겨찾기
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class UserFavoriteModel extends BaseModel {
	
	private String userId;

	private String sysMenuId;

	private String menuNm;

	private String url;

	private String icon;

	private String title;

	private String href;

	private String manualFlag;

	private String explanFlag;
	private String languageKey;

	private int sortOrder;
}