package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class StepperCriteria extends ParamModel {
	
	private String stepperGrpCd;
	private String stepperMstCd;
	private String useFlag;
}