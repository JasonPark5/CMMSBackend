package com.psm.boot.sts.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class StatisticalCriteria extends ParamModel {
    public String plantCd;
}
