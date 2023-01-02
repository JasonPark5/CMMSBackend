package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class CodeGrpModel extends BaseModel {
	// 도메인 코드
	private String domainCd;

	// 코드그룹
	private String codeGrpCd;

	// 도메인 그룹명
	private String codeGrpNm;

	// 일반사용자 수정불가 여부(Y:수정불가)
	private String systemFlag;
}
