package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 시퀀스 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class SequenceModel extends BaseModel {
	
	// 시퀀스_ID
	private String sequenceId; 
	
	// 시퀀스명
	private String sequenceNm;
	
	// 현재값
	private String currentVal;
	
	// PREFIX
	private String prefix;
	
	// 숫자자리수
	private String numLength;
	
	// 증가율
	private String increaseRate; 
	
	// 유효여부
	private String useFlag; 
	
	// 설명
	private String description;  

}