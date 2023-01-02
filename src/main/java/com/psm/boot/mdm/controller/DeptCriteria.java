package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class DeptCriteria extends ParamModel {
    public String deptCd;
    public String deptNm;
    public String plantCd;
    public String useFlag;
}
