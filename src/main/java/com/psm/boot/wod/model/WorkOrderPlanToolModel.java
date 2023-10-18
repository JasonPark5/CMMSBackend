package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkOrderPlanToolModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	// 작업계획일련번호
	private String workPlanWorkId;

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

	// 사용시작일
	private String toolStartDt;

	// 사용종료일
	private String toolEndDt;

	private String toolDtStr;

}
