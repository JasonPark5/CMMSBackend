package com.psm.boot.min.model;

import lombok.Data;

@Data
public class EquipmentMaintainModel {


    // 검색
    private String year;
    private String resultCd;
    private String safCheckTypeCd1;
    private String safCheckTypeCd2;
    private String noPlanResultEnrollFlag;
    private String startYmd;
    private String endYmd;

    private String equipKey;
    // 사업장
    private String plantCd;
    private String plantName;

    private String resultName;
    // 설비코드
    private String equipmentCd;

    // 대분류
    private String upEquipmentTypeCd;
    private String upEquipmentTypeName;

    // 설비유형 코드
    private String equipmentTypeCd;
    private String equipmentTypeName;

    // 점검/정비 유형
    private String typeCd;
    private String typeName;

    // 설비명
    private String equipmentName;

    // 설비명(코드)
    private String equipmentCdName;

    // 현황분류
    private String statusTypeCd;
    private String statusTypeName;

    // 진행상태
    private String statusName;

    // 계획/무계획 여부
    private String noPlanName;

    // 실제점검/정비일
    private String realDate;
    private String realMonth;
    private String realDateT;
    private String realMonthT;
    // 이전 점검/정비일
    private String recentInspectionDate;
    private String recentTypeName;

    // 실제 점검/정비자
    private String userId;
    private String userName;

    // 점검/정비 부서
    private String deptCd;
    private String deptName;

    // 차기법정예정월
    private String nextMonth;

    // 관렵법규
    private String relatedLaws;
    private String relatedLawsName;

    // 점검주기
    private String inspectionCycleCd;
    private String pmCycleCd;
    private String cycleName;

    private String lawEquipmentFlagName;

    private String minEquipmentCheckId;
    private String minEquipmentMaintenanceId;

}
