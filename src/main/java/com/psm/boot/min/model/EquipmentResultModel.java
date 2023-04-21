package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentResultModel extends BaseModel {
    // 설비점검 일련 번호
    private String minEquipmentCheckId;

    // 선택 및 추가한 항목의 일련번호 생성
    private String minEquipmentTypeCheckItemId;

    // 검사항목 명
    private String checkItemName;

    // 검사방법 명
    private String checkWayName;

    // 점검 결과
    private String checkResult;

    // 적합/부적합
    private String judgmentResultTypeCd;
    private String judgmentResultTypeName;

    // 점검항목명
    private String checkItemNm;
    // 적합/부적합
    private String checkCaution;
    // 적합/부적합
    private String decisionBasis;
    private String mergeSet;


    // 개선번호(,구분자)
    private String sopImprovementIds;

    // 개선구분(,구분자)
    private String ibmClassCds;

    // 개선진행상태(,구분자)
    private String ibmStepNames;

    // 개선툴팁
    private String ibmTooltip;

}
