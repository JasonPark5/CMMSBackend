package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 메시지상세 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class MsgDtlModel extends BaseModel {
	
	// 마스터코드
	private String mstCd;

	// 라벨코드
	private String msgCd;
	private String code;

	// 라벨값
	private String msgVal;
	private String valKo;

	// 라벨값-영문
	private String msgValEn;
	private String valEn;

	// 라벨값-일본어
	private String msgValJa;
	private String valJa;

	// 라벨값-중국어간체
	private String msgValZhCn;
	private String valCn;

	// 라벨값-중국어번체
	private String msgValZhTw;
	private String valTw;

	// 사용여부
	private String useFlag;

}