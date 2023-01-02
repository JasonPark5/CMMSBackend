package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SopListModel extends BaseModel {
	private int idx;
	// 안전작업 표준 일련번호
	private String mdmSopId;

	// 사업장코드
	private String plantCd;
	private String plantNName;

	// 단위공정 코드
	private String subProcessCd;

	// 안전작업 표준 번호
	private String sopNo;

	// 세부공정(작업) 명
	private String sopName;
	
	private String img;

	// 단위공정 명
	private String subProcessName;
	private String processName;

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

	private String sopStepHazardFactorId;
	// 유해위험요인 일련번호
	private String mdmHazardFactorsId;
	// 유해위험요인명
	private String riskHazardName;
	// 유해위험요인 분류 코드
	private String ramRiskHazardClassCd;
	// 유해위험요인 분류명
	private String ramRiskHazardClassName;
	// 관련근거(법적기준)
	private String relevantLegalStandards;

	// 위험발생 원인
	private String hazardOccurReason;

	// 위험발생 결과
	private String hazardOccurResult;
	
	private String sysAttachFileId;
	
	private String downPath;
}
