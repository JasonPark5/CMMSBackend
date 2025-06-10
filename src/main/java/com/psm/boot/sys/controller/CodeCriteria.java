package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class CodeCriteria extends ParamModel {
	
	// 상세 코드
	private String srchCode;
	
	// 도메인 코드
	private String srchDomainCd;
	
	// 그룹 코드
	private String srchCodeGrpCd;

	// 마스터코드명
	private String srchMstNm;

	// 그룹 명
	private String srchCodeGrpNm;

	// 시스템용여부-Y의 경우 사용자수정불가
	private String srchSystemYn;
	
	// 사용여부
	private String srchUseFlag;
	
	private String attrVal1;
	private String attrVal2;
	private String attrVal3;

	private String langs;

	private String[] codeGroupCds;
}