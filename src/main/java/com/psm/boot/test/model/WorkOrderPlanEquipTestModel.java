package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkOrderPlanEquipTestModel extends BaseModel implements WorkEquipCriteria {
    private String workPlanId;

    private String mainEquipFlag;
    private Boolean disable;
    // 대상 설비
    private String equipmentCd;
    private String equipmentNo;
    private String equipmentNum;
    private String equipmentName;

    // 기능위치
    private String funcLocationCd;
    private String funcLocationName;

    private String equipmentTypeCd;
    private String equipmentTypeName;
    private String subProcessCd;
    private String processName;
    private String discardFlag;
}
