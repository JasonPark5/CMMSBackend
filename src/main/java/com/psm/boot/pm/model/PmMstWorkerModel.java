package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class PmMstWorkerModel extends BaseModel {

	// PM 마스터 일련번호
	private String pmMstId;

	private String deptCd;
	private String deptName;
	// 작업자 사번
	private String workerId;
	private String workerName;
	private String jobKindName;
	private String jobKindGradeName;

	// 작업일
	private String termDt;

	// 시작시간
	private String termStartTm;

	// 종료시간
	private String termEndTm;
}
