package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SopStepHazardFactorModel extends BaseModel {
	private String sopStepHazardFactorId;
	// 안전작업 표준 일련번호
	private String mdmSopId;

	// 작업단계 번호
	private String jobStepId;
	private String jobStepNo;

	// 유해위험요인 일련번호
	private String mdmHazardFactorsId;

	// 위험발생 원인
	private String hazardOccurReason;

	// 위험발생 결과
	private String hazardOccurResult;
}
