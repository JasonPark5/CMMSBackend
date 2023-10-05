package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentDailyItemModel extends BaseModel {
    // 점검항목 id
    private String checkTypeItemId;
    // 점검항목 id
    private String checkItemId;

    // 사업장코드
    private String plantCd;

    private String equipmentCd;
    // 설비유형 코드
    private String equipmentTypeCd;

    // 부품코드
    private String checkItemPartCd;

    // 부품명
    private String checkItemPartName;

    // 점검항목명
    private String checkItemName;

    // 점검기준
    private String checkStandard;

    // 점검항목
    private String checkItemMethod;

    // 점검주기
    private String checkItemCycleCd;

	// 경고 상한값
	private float gaugeWarnUcl;
	
	// 경고 하한값
	private float gaugeWarnLcl;
	
	// 실행 상한값
	private float gaugeExecUcl;
	
	// 실행 하한값
	private float gaugeExecLcl;

    // 순번
    private int sortOrder;

    // 검사방법
    private String checkMethodCd;

    // 판정기준
    private String decisionBasis;

    // 점검시 안전사항
    private String checkCaution;

    // CBM 종류(관찰, 수치)
    private String cbmTypeCd;

    // CBM여부
    private String cbmFlag;

}
