package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOverResultModel extends BaseModel {
	// 작업허가서 연장정보 번호
	private String sopOverResultId;

	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 연장시간
	private String overTime;

	// 연장사유
	private String overReason;
}
