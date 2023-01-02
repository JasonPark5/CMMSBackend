package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SopStepModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSopId;

	// 작업단계 번호
	private String jobStepId;
	private String jobStepNo;

	// 작업단계 명
	private String jobStepName;

	// 작업단계 설명
	private String jobStepDesc;

	// 안전작업방법(주의사항)
	private String saftyWorkMethod;

	// 안전보호구 수기 입력
	private String saftyShied;

	// 사용공구
	private String useTool;

	// 주의사항
	private String caution;

	// 사용여부
	private String useFlag;
}
