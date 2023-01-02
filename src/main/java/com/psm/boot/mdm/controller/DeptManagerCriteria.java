package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

@Data
public class DeptManagerCriteria extends ParamModel {
    public String deptCd;
    public String plantCd;
}
