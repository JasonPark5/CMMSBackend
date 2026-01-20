package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class EquipmentClassModel extends BaseModel  {
    private String equipmentTypeCd;
    private String plantCd;
    private String plantName;
    private String equipmentTypeName;
    private String upEquipmentTypeCd;
    private String remarks;
    private String useFlag;
    private String useFlagNm;
}
