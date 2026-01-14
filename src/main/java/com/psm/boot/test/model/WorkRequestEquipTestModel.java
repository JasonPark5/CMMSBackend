package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkRequestEquipTestModel extends BaseModel implements WorkEquipCriteria {
    private String woRequestId;
    private String mainEquipFlag;
    private String equipmentCd;
    private String equipmentNo;
    private String equipmentName;
    private String funcLocationCd;
    private String funcLocationName;
    // 정비요청 승인 시
    private String workPlanId;
}
