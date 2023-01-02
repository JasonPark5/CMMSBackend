package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class ProcessCriteria extends ParamModel {
    public String plantCd;
    public String deptCd;
    public String processCd;
    public String processNo;
    public String upProcessCd;
    public String useFlag;
    public String psmFlag;
    public String processLevelCd;
}