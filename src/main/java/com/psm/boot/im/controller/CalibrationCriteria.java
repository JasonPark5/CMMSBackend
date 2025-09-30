package com.psm.boot.im.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper=false)
public class CalibrationCriteria extends ParamModel {
    private String instrumentId;
    private String calibrationStartDate;
    private String calibrationEndDate;
    private String checkResultCd;
    private String regDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
}
