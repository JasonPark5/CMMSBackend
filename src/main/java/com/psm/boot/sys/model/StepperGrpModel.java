package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class StepperGrpModel extends BaseModel {
	// STEPPER 그룹코드
	private String stepperGrpCd;

	// STEPPER 그룹명
	private String stepperGrpNm;
}
