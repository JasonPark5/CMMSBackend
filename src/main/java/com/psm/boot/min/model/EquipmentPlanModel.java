package com.psm.boot.min.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentPlanModel extends BaseModel {

    // 설비점검 일련 번호
    private String minEquipmentCheckId;

    // 사업장 코드
    private String linkData;

    private String plantCd;
    private String plantName;

    private String startYmd;
    private String endYmd;
    // 설비코드
    private String equipmentNo;
    private String equipmentCd;
    private String equipmentName;

    private String funcLocationCd;
    private String costCenterCd;

    private String equipmentCdName;

    // 계획수립/점검중/점검완료
    private String checkStatusCd;
    private String checkStatusName;

    // 설비유형 코드
    private String equipmentTypeCd;
    private String equipmentTypeName;
    // 공통코드(법정(정기)/자체(일상))
    private String equipmentCheckKindCd;
    private String equipmentCheckKindNm;
    // 점검부서
    private String checkDeptCd;
    private String checkDeptName;

    // 점검 예정일
    private String checkScheduleDate;

    // 점검 예정자 ID
    private String checkScheduleUserId;
    private String checkScheduleUserName;

    // MOC 번호
    private String sopMocId;
    private String sopMocName;

    // 점검자 ID
    private String checkUserId;
    private String checkUserName;

    // 점검일
    private String checkDate;

    // 점검결과 요약
    private String checkResultSummary;

    // 적합/부적합
    private String checkResultCd;
    private String checkResult;
    private String checkResultName;

    // 올해점검대상
    private String targetYn;

    // 등급, 평가점수
    private String grade;
    private String estimationScore;

    // 고장정비 여부
    private String cmFlag;
    // 예방정비 주기
    private String pmFlag;
    // 관렵법규
    private String relatedLaws;
    private String relatedLawsName;

    private String inspectionCycleCd;
    private String inspectionCycleName;

    private String selfCycleCd;
    private String selfCycleName;

    private String recentInspectionDate;
    private String recentSelfDate;
    // Y/N
    private String checkCompleteFlag;
    // Y/N
    private String noPlanResultEnrollFlag;
    private String noPlanName;

    private String lawEquipmentFlag;

    // Step에 따른 checkbox disable
    private Boolean disable;

    private String nextMonth;

    private String statusCd;
    // 점검항목별 결과
    private List<EquipmentResultModel> equipmentResultList;
    private List<EquipmentResultModel> equipmentResultCbmList;
    // 설비점검 개선
    private List<EquipmentImproveModel> equipmentImproveModels;

    // 일정지연여부
    private boolean delayFlag;

}
