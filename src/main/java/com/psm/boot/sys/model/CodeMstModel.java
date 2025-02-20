package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class CodeMstModel extends BaseModel {

	// 코드그룹
	private String codeGrpCd;
	private String codeGrpNm;

	private String langs;
	// 코드
	private String code;

	// 코드명
	private String codeName;
	private String codeNameKr;

	// 코드명-영어
	private String codeNameEn;

	// 코드명-일본어
	private String codeNameJa;

	// 코드명-중국어간체
	private String codeNameZhCn;

	// 코드명-중국어번체
	private String codeNameZhTw;

	// 추가속성1
	private String attrVal1;

	// 추가속성2
	private String attrVal2;

	// 추가속성3
	private String attrVal3;

	// 추가속성4
	private String attrVal4;

	// 정렬순서
	private int sortOrder;

	// 사용여부
	private String useFlag;

	// 비고
	private String description;
}
