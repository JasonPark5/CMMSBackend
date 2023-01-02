package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 라벨상세 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class LblDtlModel extends BaseModel {
	
	// 마스터코드
	private String mstCd;

	// 라벨코드
	private String lblCd;

	// 라벨값
	private String lblVal;

	// 라벨값-영문
	private String lblValEn;

	// 라벨값-일본어
	private String lblValJa;

	// 라벨값-중국어간체
	private String lblValZhCn;

	// 라벨값-중국어번체
	private String lblValZhTw;

	// 사용여부
	private String useFlag;
}