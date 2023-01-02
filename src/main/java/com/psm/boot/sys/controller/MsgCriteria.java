package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class MsgCriteria extends ParamModel {
	
	// 마스터코드
	private String mstCd;
	
	// 메시지코드
	private String msgCd;
	
	// 사용여부
	private String useFlag;
}