package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentMaintenanceModel extends BaseModel {

    // 설비정비 일련 번호
    private String minEquipmentMaintenanceId;

    private String linkData;
    // 사업장 코드
    private String plantCd;
    private String plantName;

    private String startYmd;
    private String endYmd;

    // 설비코드
    private String equipmentNo;
    private String equipmentCd;
    private String equipmentName;

    private String equipmentCdName;

    // 계획수립/정비중/정비완료
    private String maintenanceStatusCd;
    private String maintenanceStatusNm;

    // 설비유형 코드
    private String equipmentTypeCd;
    private String equipmentTypeName;

    // 공통코드(예방/예지/고장)
    private String equipmentCheckTypeCd;
    private String equipmentCheckTypeName;

    // 정비부서 입회자
    private String memDeptEntrantUserId;
    private String memDeptEntrantUserName;

    // 정비 예정일
    private String maintenanceDueDate;

    // 정비 예정자 ID
    private String maintenanceDueUserId;
    private String maintenanceDueUserName;

    // MOC 일련번호
    private String sopMocId;
    private String mocNo;

    // 정비자 ID
    private String maintenanceUserId;
    private String maintenanceUserName;

    // 정비자 자격사항
    private String maintenanceQualifications;

    // 정비일
    private String maintenanceDate;

    // 정비결과 요약
    private String maintenanceResultSummary;

    // 적합/부적합
    private String inspResultAfterMemCd;
    private String inspResultAfterMemName;

    // Y/N
    private String maintenanceCompleteFlag;
    private String maintenanceCompleteFlagName;
    // Y/N
    private String noPlanResultEnrollFlag;
    private String noPlanName;

    // 정비원인
    private String maintenanceCause;

    // 정비내용
    private String maintenanceContent;

    // 정비시간
    private String maintenanceStartTime;
    private String maintenanceEndTime;
    private String maintenanceTimeT;

    // 운전정지 시간
    private String stopDrivingStartTime;
    private String stopDrivingEndTime;
    private String stopDrivingTimeT;

    // Step에 따른 checkbox disable
    private Boolean disable;

    // 관리자의 검토 의견
    private String reviewOpinionOfMananger;

    private String relatedLaws;
    private String relatedLawsName;

    private String pmCycleCd;
    private String pmCycleName;

    private String nextMonth;
    private String recentInspectionDate;

    private String grade;

    // 보고서번호
    private String reportNo;

    // 관리자확인
    private String managerConfirm;

    // 고장심각도
    private String failureSeverity;

    // 고장모드
    private String failureMode;

    // 이용불능시간
    private String noUseStartTime;

    // 이용불능시간
    private String noUseEndTime;

    // 누계횟수
    private String totalNumber;

    // 총가동시간
    private String allDrivingStartTime;

    // 총가동시간
    private String allDrivingEndTime;

    // 작업허가서 일련번호
    private String sopWorkPermitId;
    private String permitTypeCd;
    private String workSummary;
}
