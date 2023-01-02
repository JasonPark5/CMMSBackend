package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class SwsCriteria extends ParamModel {
    public String plantCd;
	// 안전작업 표준 일련번호
    public String mdmSwsId;
    public String equipmentCd;
    public String funcLocationCd;
    public String materialCd;
    public String workImportantCd;
    public String mdmSwsVendorCd;
    public String mdmSwsStepId;
    public String mdmSwsToolId;
    public String mdmSwsWorkerId;
	public String groupId;
	public String useFlag;
}
