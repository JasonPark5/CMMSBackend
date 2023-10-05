package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class EquipmentResultImproveModel extends BaseModel {
    // 설비점검 일련 번호
    private String minEquipmentCheckId;

    // 선택 및 추가한 항목의 일련번호 생성
    private String minEquipmentTypeCheckItemId;

    // 검사항목 명
    private String checkItemName;

    // 점검 결과
    private String checkResult;

    // 적합/부적합
    private String judgmentResultTypeCd;
    private String judgmentResultTypeName;

    // 판정기준
    private String decisionBasis;

    // 점검시 안전사항
    private String checkCaution;

    // 검사방법
    private String checkMethodCd;
    private String checkMethodName;

    // 경고 상한값
    private Long gaugeWarnUcl;

    // 부품명
    private String checkItemPartName;

    // 경고 하한값
    private Long gaugeWarnLcl;

    // 실행 상한값
    private Long gaugeExecUcl;

    // 실행 하한값
    private Long gaugeExecLcl;


    private String mergeSet;


    // 개선번호(,구분자)
    private String sopImprovementIds;

    // 개선구분(,구분자)
    private String ibmClassCds;

    // 개선진행상태(,구분자)
    private String ibmStepNames;

    // 개선툴팁
    private String ibmTooltip;

    private int sortOrder;

    private String cbmTypeCd;
    private String cbmTypeName;

    private String cbmFlag;
    private String cbmValue;
}
