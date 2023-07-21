package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class EquipmentClassItemModel extends BaseModel {
    private String equipmentTypeSpecId;
    private String equipmentTypeCd;
    private String equipmentTypeName;
    private String plantCd;
    private String plantName;
    private String sortOrder;
    private String item;
    private String itemDesc;
    private String itemValue;
    private String itemUnit;
}
