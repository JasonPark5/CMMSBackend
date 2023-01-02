package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class UserMenuModel extends BaseModel {
    private String userId;
    private String userName;
    private String deptNm;
    private String sysMenuId;
    private String menuNm;
    private String menuLvl;
    private String upMenuId;
    private String url;
    private String sortOrder;
    private String accessYn;
    private String writeYn;
    private String authGrpMenuYn;
    private String allPlantAccessCd;
    private String dlgtFromDt;
    private String dlgtToDt;
    private String menuFullPath;
    private String color;
    private String menuIcon;
    private String favoriteFlag;
    private String manualFlag;
    
}
