package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentImproveModel extends BaseModel {
    // 공정사고 일련번호
    private String hhmHazardousMachineryId;

    // 번호
    private String equipImproveId;

    // 설비점검 일련 번호
    private String minEquipmentCheckId;

    // 세부위치
    private String locationDetail;

    // 유해위험기계기구점검, 설비점검 구분
    private String equipTypeCd;
    private String equipTypeName;

    // 상세
    private String improveMeasures;

    // 발견사항
    private String findings;

    // 개선번호(,구분자)
    private String sopImprovementIds;

    // 개선진행상태(,구분자)
    private String ibmStepNames;

    // 즉시조치, 요청 구분
    private String ibmClassCds;

    private String ibmTooltip;
}
