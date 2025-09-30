package com.psm.boot.im.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper=false)
public class InstrumentCriteria extends ParamModel {
    private String plantCd;
    private String managementDept;
    private String instrumentTypeCd;
    private String calibrationDueStartDate;
    private String calibrationDueEndDate;
    private String equipmentCd;
}
