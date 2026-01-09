package com.psm.boot.test.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

@Data
public class WorkRequestTestCriteria extends ParamModel {
    public String woRequestId;
    public String plantCd;
    public String[] reqDateRange;
    public String requestDeptCd;
    public String issueDeptCd;
    public String woRequestStepCd;
}
