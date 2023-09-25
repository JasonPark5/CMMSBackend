package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsWorkerModel extends BaseModel {
	// 작업계획 일련번호
	private String mdmSwsId;

	// 작업계획 일련번호
	private String mdmSwsWorkId;

	// 작업자 일련번호
	private String mdmSwsWorkerId;

	// 작업자
	private String workerName;

	// 작업자 일련번호
	private String skillName;

}
