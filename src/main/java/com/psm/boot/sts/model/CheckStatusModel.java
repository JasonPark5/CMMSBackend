package com.psm.boot.sts.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class CheckStatusModel extends BaseModel {

    private String plantCd;
    private String plantName;
    private String equipmentTypeName;
    private String equipmentNum;
    private String equipmentName;
    private String managementDeptName;
    private String equipmentLocation;
    private String funcLocationName;

    private String orderCount;
    private String requestCount;
    private String breakDownCount;
}
