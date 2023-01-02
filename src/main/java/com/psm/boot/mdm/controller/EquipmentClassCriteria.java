package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class EquipmentClassCriteria extends ParamModel {
    // 사업장 코드
    private String plantCd;

    private String equipmentTypeCd;

    private String hazardMachineFlag;

    // 사용여부
    private String useFlag;
    private String dailyFlag;
}
