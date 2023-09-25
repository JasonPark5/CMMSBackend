package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class UserModel extends BaseModel {
	public String id;
    public String userId;
    public String empNo;
    public String userName;
    public String loginId;
    public String loginPwd;
    public String deptCd;
    public String deptName;
    public String plantCd;
    public String plantName;
    public String sexCd;
    public String sexName;
    public String mobileNo;
    public String birthDate;
    public String email;
    public String jobCd;
    public String jobName;
    public String spotCd;
    public String spotName;
    public String retireFlag;
    public String retireDate;
    public String enterDate;
    public String jobKindCd;
    public String jobKindName;
    public String jobKindGradeCd;
    public String jobKindGradeName;
    private String skillName;

    public String oripassword;
    public String password;

    public String plantCds;
    public String dashboardId;
    public String url;
    public String menuNm;
    // 선임명 추가
    private String seniorName;
    // 검진주기 추가
    private String checkupCycleCd;
    private String defectManageFlag;
    // 사용자 최신 사인이미지
    private String approveSignaturePath;
    // 결재 시 사인여부
    private String approveSignature;
}
