package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanToolModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	// 작업계획 작업공구 일련번호
	private String wodWorkPlanToolId;

	// 공구명
	private String toolName;

	// 예상 사용개수
	private int toolCnt;
}
