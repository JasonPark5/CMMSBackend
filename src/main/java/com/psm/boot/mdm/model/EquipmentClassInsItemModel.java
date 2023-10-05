package com.psm.boot.mdm.model;


import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentClassInsItemModel extends BaseModel {
    // 설비유형코드
    private String equipmentTypeCd;

    // 사업장코드
    private String plantCd;

    // 부품명
    private String checkItemPartName;

    // 점검항목 번호
    private String checkItemId;

    // 점검항목 명
    private String checkItemName;

    // 검사방법
    private String checkMethodCd;

    // 판정기준
    private String decisionBasis;

    // 점검시 안전사항
    private String checkCaution;

    // 경고 상한값
    private Long gaugeWarnUcl;

    // 경고 하한값
    private Long gaugeWarnLcl;

    // 실행 상한값
    private Long gaugeExecUcl;

    // 실행 하한값
    private Long gaugeExecLcl;

    // 순번
    private int sortOrder;

    // CBM 종류(관찰, 수치)
    private String cbmTypeCd;

    // CBM여부
    private String cbmFlag;
}
