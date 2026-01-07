package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkRequestEquipModel extends BaseModel {
    private String woRequestId;
    private String mainEquipFlag;
    private String equipmentCd;
    private String equipmentNo;
    private String equipmentName;
    private String funcLocationCd;
    private String funcLocationName;
}
