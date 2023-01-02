package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class SeniorDismissalStatusModel extends BaseModel {
    // 선해임현황 key
    private String seniorStatusId;

    // 사업장
    private String plantCd;
    private String plantName;

    // 선임 dept & user
    private String seniorDeptCd;
    private String seniorDeptName;
    private String seniorUserId;
    private String seniorUserName;

    // 선임일
    private String seniorDate;

    // 관련자격증
    private String relatedCertificate;

    // 해임일
    private String dismissalDate;

    // 자격증번호
    private String certificateNo;

    // 자격취득일
    private String certificateAcquiDate;

    // 관련근거
    private String relatedReason;

    // 선임사유
    private String seniorReason;

    // 일련번호 키
    private String groupId;

    // 개정번호
    private String revisionNum;

    // 개정사유
    private String revisionContent;

    // 시스템 개정번호
    private int sysRevision;

    // 선해임 key
    private String seniorId;
    // 관련법규
    private String relatedLaws;
    private String relatedLawsName;

    // 선임자명
    private String seniorName;

    // 자격요건
    private String qualifiyRequire;

    // 구분
    private String seniorClassCd;
    private String seniorClassName;

    // 분야
    private String seniorFieldCd;
    private String seniorFieldName;

    private String dismissalFlag;
    private String dismissalFlagName;

    private List<SeniorDismissalStatusEduModel> eduStatusList;
}
