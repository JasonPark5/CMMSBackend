package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsToolModel extends BaseModel {
	// 작업지시번호
	private String mdmSwsId;

	// 작업계획일련번호
	private String mdmSwsWorkId;

	// 공기구 일련번호
	private String toolId;

	// 공기구 번호
	private String toolNo;

	// 공기구 명
	private String toolName;

	// 공기구 수량
	private String toolCnt;

	// 규격
	private String toolStandard;

}
