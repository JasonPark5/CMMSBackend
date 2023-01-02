package com.psm.boot.min.model;

import lombok.Data;

@Data
public class EquipmentImportantCycleModel {

    private String plantCd;
    private String plantName;

    private String equipmentCd;
    private String equipmentName;
    private String equipmentCdName;

    // 대분류
    private String upEquipmentTypeCd;
    private String upEquipmentTypeName;

    // 설비유형 코드
    private String equipmentTypeCd;
    private String equipmentTypeName;

    // 정비구분
    private String equipmentCheckTypeCd;

    private String equipmentCdNames;
    private String equipmentNames;
    private String equipmentCds;
    // 관리부서
    private String managementDeptNames;
    private String managementDepts;
    private String managementDeptName;

    private String processName;
    private String processNames;

    private String grade;
    private String gradeName;

    private String inspectionCycleCd;

    private String dailyInspection;
    private String twoWeeks;
    private String oneMonth;
    private String twoMonth;
    private String sixMonth;
    private String annualRemuneration;

    private String operFlag;
    private String pmFlag;
    private String predictiveFlag;
    private String cmFlag;

    private String preventiveMaintenance;
    private String predictiveMaintenance;
    private String breakdownMaintenance;
    private String operationMaintenance;

    private String mergeGroup;

}
