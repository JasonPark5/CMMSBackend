package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class AnnualInspectionModel extends BaseModel {
    // 사업장 코드
    private String plantCd;
    private String plantName;

    private String year;
    // 설비코드
    private String equipmentCdName;

    private String equipmentCd;

    // 설비명
    private String equipmentName;
    // 대분류
    private String upEquipmentTypeCd;
    private String upEquipmentTypeName;

    // 설비유형 코드
    private String equipmentTypeCd;
    private String equipmentTypeName;

    // 점검부서
    private String checkDeptCd;
    private String checkDeptNm;

    private String checkDeptNames;
    private String checkUserNames;

    // 관리부서
    private String managementDepts;
    private String managementDeptName;

    // 점검자
    private String checkUserId;
    private String checkUserName;

    // 올해점검대상
    private String targetYn;

    // 등급, 평가점수
    private String gradeName;
    private String estimationScore;

    // 고장정비 여부
    private String cmFlag;
    private String cmFlagName;
    // 예방정비 주기
    private String pmFlag;
    private String preventCycleName;

    // 관렵법규
    private String[] relatedLawList;
    private String relatedLaws;
    private String relatedLawsName;
    // 점검주기
    private String inspectionCycleCd;
    private String inspectionCycleName;

    private String selfCycleName;

    private String cycleName;

    private String recentInspectionDate;
    private String recentSelfDate;
    private String inspectionRequestDate;
    private String selfRequestDate;
    // 점검계획 1~12월
    private String mon01;
    private String mon02;
    private String mon03;
    private String mon04;
    private String mon05;
    private String mon06;
    private String mon07;
    private String mon08;
    private String mon09;
    private String mon10;
    private String mon11;
    private String mon12;

}
