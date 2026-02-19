package com.psm.boot.fol.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

import java.util.List;

@Data
public class DryerOperationLogCriteria extends ParamModel {
    public String dryerLogId;
    public String month;
    public String equipmentCds;
    public String writeUserId;
    public List<String> equipmentCdList;
    public String writeStatus;
}
