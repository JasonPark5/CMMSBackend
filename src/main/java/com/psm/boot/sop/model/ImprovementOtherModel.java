package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class ImprovementOtherModel extends BaseModel {
	private String plantCd;
	private String plantName;
	// 개선 일련번호
	private String sopImprovementId;
	
	// 개선분류코드
	private String ibmClassCd;
	
	// 개선분류명
	private String ibmClassName;

	// 제목
	private String ibmTitle;
	
	// 개선요청부서명
	private String improveRequestDeptName;
	
	// 개선요청자명
	private String improveRequestUserName;

	// 개선요청내용
	private String improveRequestContents;

	// 개선진행단계
	private String ibmStepCd;
	
	// 개선진행단계명
	private String ibmStepName;
	
	// 개선진행단계 색상
	private String stepColorClass;

	// 관련테이블 키
	private String relationTableKey;

	// 관련업체_기술
	private String relationVendor;

	// 조치예정일
	private String actionScheduleDate;

	// 조치완료 요청일
	private String actionCompleteRequestDate;

	// 검토완료 요청일
	private String reviewCompleteRequestDate;

	// 조치완료일
	private String actionCompleteDate;
	
	// 조치대상 flag
	private String actionFlag;
	
	// 조치업체
	private String actionVendorCd;
	private String actionVendorName;

	// 조치부서_조치부서는 변경가능
	private String actionDeptCd;
	
	// 조치부서명_조치부서는 변경가능
	private String actionDeptName;

	// 조치내용_조치부서에서
	private String actionContents;

	// 요청부서 조치결과 검토_요청부서에서
	private String reviewContents;

	// 조치완료 확인자_부서장 또는 공장장
	private String actionCompleteCheckUserId;
	
	// 조치완료 확인자명_부서장 또는 공장장
	private String actionCompleteCheckUserName;

	// 조치완료 확인자 확인 여부
	private String actionCompleteCheckFlag;
	
	// 요청취소사유
	private String requestRejectReason;
	
	// 개선요청
	private String improveRequest;

}
