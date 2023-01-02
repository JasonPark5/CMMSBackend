package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class CodeDomainModel extends BaseModel {
	// 도메인 코드
	private String domainCd;

	// 도메인 명
	private String domainNm;

	// 비고
	private String description;

	// 사용여부
	private String useFlag;
}
