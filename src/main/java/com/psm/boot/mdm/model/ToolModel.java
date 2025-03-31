package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class ToolModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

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

	// 취득일
	private String toolDate;

	// 취득원가
	private String toolPrice;

	// 비고
	private String remark;

	// 사용여부
	private String useFlag;

}
