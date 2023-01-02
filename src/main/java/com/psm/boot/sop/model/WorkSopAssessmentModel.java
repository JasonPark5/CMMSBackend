package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkSopAssessmentModel extends BaseModel {
	// 작업허가서_작업위험성평가_일련번호
	private String sopWorkSopAssessmentId;
	
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 작업단계 명
	private String jobStepName;

	// 유해위험요인명
	private String riskHazardName;

	// 안전조치사항
	private String safetyActionMeasures;

	// 조치/교육완료여부
	private String actionEducationFlag;

	// 개선전 빈도
	private int beforeFrequency;

	// 개선전 강도
	private int beforeStrength;

	// 개선전 위험도
	private int beforeRisk;

	// 개선후 빈도
	private int afterFrequency;

	// 개선후 강도
	private int afterStrength;

	// 개선후 위험도
	private int afterRisk;
}
