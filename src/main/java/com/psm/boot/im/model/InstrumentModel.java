package com.psm.boot.im.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

import javax.annotation.Nullable;

@Data
public class InstrumentModel extends BaseModel {
    private String instrumentId;
    private String instrumentModel;
    private String instrumentTypeCd;
    private String instrumentLocation;
    private String processRange;
    private String toleranceType;
    private String instrumentUnitCd;
    private String criticality;
    private String deptCd;
    private String cycleAmount;
    private String calibrationDueDate;
    private String manufacturingCompany;
    private String equipmentCd;

    private String plantCd;
    private String instrumentName;
    private String instrumentSerial;
    private String cycleUnit;
    private String deviceUnit;
    private String deviceRangeMin;
    private String deviceRangeMax;
    private String toleranceValue;


    @Nullable
    private  String deviceUnitName;
    @Nullable
    private  String instrumentTypeName;
    @Nullable
    private String equipmentName;
    @Nullable
    private  String plantName;
    @Nullable
    private String deviceRange;
    @Nullable
    private String managementDeptName;
    @Nullable
    private String regUserId;
    @Nullable
    private String chgUserId;
}

