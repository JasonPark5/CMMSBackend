package com.psm.boot.sop.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class ImprovementCriteria extends ParamModel {	
	// 개선 일련번호
	private String sopImprovementId;

	// 사업장코드
	private String plantCd;

	// 조치완료 요청일
	private String[] actionCompleteRequestDates;

	// 업무분류코드
	private String ibmTaskTypeCd;
	private String ibmClassCd;

	// 관련테이블 키
	private String relationTableKey;

	// 개선진행단계
	private String ibmStepCd;
	private String ibmStepVendorFlag;

	// 개선요청부서
	private String improveRequestDeptCd;

	// 조치부서_조치부서는 변경가능
	private String actionDeptCd;
	private String actionVendorCd;
	private String actionFlag;
	
	// 지연여부
	private String overFlag;
	
	// 임시대책 개선 여부
	private String tempTaskFlag;

	// 조치완료일
	private String[] actionCompleteDates;
	
	// 보완필요 업무 확인
	private String suppleFlag;

	// 보완진행단계
	private String ibmSuppleStepCd;
	
	public ImprovementCriteria() {
		
	}
	
	public ImprovementCriteria(String ibmTaskTypeCd, String relationTableKey) {
		super();
		this.ibmTaskTypeCd = ibmTaskTypeCd;
		this.relationTableKey = relationTableKey;
	}
}