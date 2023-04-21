package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentMaintainsPrintModel extends BaseModel {

    // 사업장 코드
    private String plantName;

    // 설비코드
    private String equipmentNo;
    private String equipmentCd;
    private String equipmentName;

    private String equipmentCdName;

    private String statusTypeName;
    private String resultName;
    private String typeName;
    private String realDate;
    private String resultContent;
    private String reviewOpinionOfManager;

    // 공통코드(예방/예지/고장)
    private String equipmentCheckTypeCd;
    private String equipmentCheckTypeName;

    // 정비자 자격사항
    private String maintenanceQualifications;

    // 정비일
    private String maintenanceDate;

    // 정비결과 요약
    private String maintenanceResultSummary;

    // 정비원인
    private String maintenanceCause;

    // 정비내용
    private String maintenanceContent;

    // 정비시간
    private String maintenanceTime;

    private String stopDrivingTime;

    // 관리자의 검토 의견
    private String reviewOpinionOfMananger;

    // 보고서번호
    private String reportNo;

    // 관리자확인
    private String managerConfirm;

    // 고장심각도
    private String failureSeverity;

    // 고장모드
    private String failureMode;

    // 이용불능시간
    private String noUseTime;

    // 누계횟수
    private String totalNumber;

    // 총가동시간
    private String allDrivingTime;
}
