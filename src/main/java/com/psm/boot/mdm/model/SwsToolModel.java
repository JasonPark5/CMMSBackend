package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsToolModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSwsId;

	// 작업공구 일련번호
	private String mdmSwsToolId;

	// 공구명
	private String toolName;

	// 예상 사용개수
	private int toolCnt;
}
