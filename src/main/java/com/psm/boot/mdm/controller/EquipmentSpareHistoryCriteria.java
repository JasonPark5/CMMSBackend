package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class EquipmentSpareHistoryCriteria extends ParamModel {
    // 사업장 코드
    private String plantCd;
    private String equipmentCd;
    private String equipmentBomCd;
    public String inoutType;

    public String [] conductDts;
   	public String [] inoutDts;
}
