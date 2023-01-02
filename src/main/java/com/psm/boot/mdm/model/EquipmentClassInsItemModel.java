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
    private String click;
    private String rowkey;
}
