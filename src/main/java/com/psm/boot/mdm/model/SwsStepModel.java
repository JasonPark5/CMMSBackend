package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsStepModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSwsId;

	// 안전작업 표준 절차일련번호
	private String mdmSwsStepId;

	// 작업절차
	private String mdmSwsStepName;

	// 예상 소요시간
	private String termTm;

	// 사용여부
	private String useFlag;

	// 작업절차 순서
	private int sortOrder;
}
