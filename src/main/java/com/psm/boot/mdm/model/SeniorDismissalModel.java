package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class SeniorDismissalModel extends BaseModel {
    // 선해임 key
    private String seniorId;

    // 관련법규
    private String relatedLaws;
    private String relatedLawsName;

    // 자격요건
    private String qualifiyRequire;

    // 선임자명
    private String seniorName;

    // 선임기준
    private String seniorStandard;

    // 구분
    private String seniorClassCd;
    private String seniorClassName;

    // 신고/선임 코드
    private String reportAppointCd;
    private String reportAppointName;

    // 분야
    private String seniorFieldCd;
    private String seniorFieldName;

    // 사용여부
    private String useFlag;

    private List<SeniorDismissalEduModel> eduList;
}
