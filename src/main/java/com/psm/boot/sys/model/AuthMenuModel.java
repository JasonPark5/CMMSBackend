package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

/**
 * 권한그룹별 메뉴
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class AuthMenuModel extends BaseModel {
	// 권한코드 SEQ
	private String sysAuthGrpId;

	// 메뉴 ID
	private String sysMenuId;
	private String upMenuId;

	private String menuNm;

	private String padMenuNm;

	private String MenuSortStr;

	private String url;

	private String menuIcon;

	private String sortOrder;

	private String menuLvl;

	private String useFlag;
	private String manualFlag;
	// 사용자 쓰기권한 여부
	private String userWriteFlag;

	// 부서 쓰기권한 여부
	private String deptWriteFlag;
	
	private boolean editableFlag;
	
	private String mobileFavoriteFlag;

	private String explanFlag;
	private String languageKey;

	private String menuViewMethod;
	
	// 메뉴용 json 변환
    private List<AuthMenuModel> nodes = new ArrayList<>() ;
    public AuthMenuModel() {
    }
    public void addChild(AuthMenuModel child) {
        this.nodes.add(child);
    }
}