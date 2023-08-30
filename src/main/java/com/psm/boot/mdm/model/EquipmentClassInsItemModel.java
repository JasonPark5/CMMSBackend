package com.psm.boot.mdm.model;


import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentClassInsItemModel extends BaseModel {
    private String equipmentTypeCd;
    private String plantCd;
    private String equipmentCheckTypeCd;
    private String equipmentCheckTypeNm;
    private String checkItemNo;
    private String checkItemNm;
    private String checkMethodCd;
    private String checkMethodNm;
    private String decisionBasis;
    private String checkCaution;
	private float gaugeWarnUcl;	// 경고 상한값
	private float gaugeWarnLcl;	// 경고 하한값
	private float gaugeExecUcl;	// 실행 상한값
	private float gaugeExecLcl;	// 실행 하한값
    private String click;
    private String rowkey;
}
