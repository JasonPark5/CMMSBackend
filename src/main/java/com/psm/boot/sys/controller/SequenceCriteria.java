package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class SequenceCriteria extends ParamModel {
	
	// 시퀀스아이디
	private String sequenceId;
	
	// 시퀀스명
	private String sequenceNm;
	
	// 사용여부
	private String useFlag;
}