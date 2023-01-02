package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 환경설정마스터 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class EnvSetMstModel extends BaseModel {
	// 환경설정 마스터코드
	private String envCd;

	// 환경설정 코드명
	private String envName;

	// 코드마스터 설명
	private String description;

	// 설정 값
	private String attrVal01;

	// 추가속성 2
	private String attrVal02;

	// 추가속성 3
	private String attrVal03;

	// 추가속성 4
	private String attrVal04;

	// 사용여부
	private String useFlag;

}