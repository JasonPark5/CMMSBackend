package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class EquipmentClassAttrDefModel extends BaseModel {
    private String attrDefId;
    private String attrName;
    private String equipmentTypeCd;
    private String equipmentTypeName;
    private String dataType;
    private String unit;
    private int sortOrder;
    private String useFlag;
    // 상위, 하위 구분 ( 'PARENT' / 'CHILD' ); derived
    private String sourceType;
}
