package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class DailyImproveModel extends BaseModel {
    // 설비유형코드
    private String equipmentTypeCd;
    private String equipmentTypeName;

    private String equipmentCd;
    private String equipmentName;
    private String equipmentNo;

    private String sopImprovementId;

    // 개선번호(,구분자)
    private String sopImprovementIds;

    // 개선진행상태(,구분자)
    private String ibmStepNames;

    // 즉시조치, 요청 구분
    private String ibmClassCds;

    // 일자구분
    private String tableKeys;

    private String ibmTooltip;

}
