package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import com.psm.boot.sop.model.ImprovementActionUserModel;
import lombok.Data;

import java.util.List;

@Data
public class DailyImproveModel extends BaseModel {
    // 설비유형코드
    private String equipmentCd;
    private String equipmentName;
    // 부품명
    private String checkItemPartName;

    private String checkDate;

    private String checkItemMethod;
    private String checkItemName;
    private String checkStandard;

    // 개선 일련번호
   	private String sopImprovementId;

   	// 사업장 코드
   	private String plantCd;

   	// 사업장 명
   	private String plantName;

   	// 개선분류코드
   	private String ibmClassCd;

   	// 개선분류명
   	private String ibmClassName;

   	// 업무분류코드
   	private String ibmTaskTypeCd;

   	// 업무분류명
   	private String ibmTaskTypeName;

   	// 제목
   	private String ibmTitle;

   	// 개선요청부서
   	private String improveRequestDeptCd;

   	// 개선요청부서명
   	private String improveRequestDeptName;

   	// 개선요청자
   	private String improveRequestUserId;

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

   	// 조치 대상명
   	private String actionName;

   	// 조치대상 flag
   	private String actionFlag;

   	// 조치업체
   	private String actionVendorCd;
   	private String actionVendorName;

   	// 조치부서_조치부서는 변경가능
   	private String actionDeptCd;

   	// 조치부서명_조치부서는 변경가능
   	private String actionDeptName;
   	private String actionUserNames;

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

   	// 조치완료 지연일
   	private int completeDateOver;

   	// 개선 전 이미지 url
   	private String beforeImage;

   	// 개선 후 이미지 url
   	private String afterImage;

   	// 목표일 - 지연
   	private String targetDate;

   	// 지연사유
   	private String delayReason;

   	// 업체 지연 목표 완료 flag
   	private String delayVendorFlag;

   	// 적합/보완 여부
   	private String suppleFlag;
   	private String suppleFlagName;

   	// 개선보완진행단계
   	private String ibmSuppleStepCd;
   	private String ibmSuppleStepName;

   	// 보완할 사항
   	private String suppleRequest;

   	// 보완완료 요청일
   	private String suppleScheduleDate;

   	// 보완처리 내용
   	private String suppleActionContents;

   	// 보완완료일
   	private String suppleCompleteDate;

   	// 보완 검토 내용
   	private String suppleReviewContents;

   	// 보완 진행 여부
   	private String suppleCheckFlag;

   	// 개선툴팁
   	private String ibmTooltip;

   	// 조치자s
   	private List<ImprovementActionUserModel> actionUsers;

}
