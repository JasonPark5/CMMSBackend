package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class EquipmentSpecMstCriteria extends ParamModel {
    // 사업장 코드
    private String plantCd;

    // 사용여부
    private String useFlag;
}
