package com.psm.boot.fol.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class OilManagementLogModel extends BaseModel {
    private String oilLogId;
    private String logDt;
    private String equipmentCd;
    private String writeUserId;
    private String writeStatusCd;

}
