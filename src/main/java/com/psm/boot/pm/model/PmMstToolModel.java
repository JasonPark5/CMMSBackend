package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class PmMstToolModel extends BaseModel {

	// PM 마스터 일련번호
	private String pmMstId;

	// 작업계획 작업공구 일련번호
	private String pmWorkPlanToolId;

	// 공구명
	private String toolName;

	// 예상 사용개수
	private int toolCnt;
}
