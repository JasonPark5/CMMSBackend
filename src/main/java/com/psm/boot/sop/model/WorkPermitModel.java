package com.psm.boot.sop.model;

import java.util.List;
import java.util.Map;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkPermitModel extends BaseModel {
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 사업장 코드
	private String plantCd;
	
	// 사업장명
	private String plantName;

	// 안전작업 표준 일련번호_SOP에서 불러와서 관련 정보 표시후 수정
	private String mdmSopId;
	
	// 안전작업 표준 작업명
	private String sopName;

	// 허가번호_(YYYYMMDD-01)
	private String permitNo;

	// 진행단계 코드
	private String swpStepCd;
	
	// 진행단계명
	private String swpStepName;

	// 신청인 부서코드
	private String applicationDeptCd;
	
	// 신청인 부서 + 사용자
	private String applicationDeptUserName;
	
	// 신청인 부서명
	private String applicationDeptName;

	// 신청인 ID
	private String applicationUserId;
	
	// 신청인명
	private String applicationUserName;

	// 허가서 구분_화기/일반
	private String permitTypeCd;
	
	// 허가서 구분_화기/일반명
	private String permitTypeName;

	// 허가일자
	private String permitDate;
	
	// 작업시작시간
	private String workStartTime;
	
	// 작업종료시간
	private String workEndTime;

	// 작업공정
	private String processCd;
	
	// 작업공정명
	private String processName;

	// 작업장소
	private String workLocation;
	
	// 담당자
	private String workManagerId;
	private String workManagerName;

	// 설비번호_설비마스터
	private String equipmentCd;
	
	// 설비명_설비마스터명
	private String equipmentName;

	// 작업개요
	private String workSummary;

	// 특별요구사항
	private String specialRequirements;
	
	// 취소사유
	private String cancelRemark;
	
	// 조치사항
	private String actionRemark;

	// 정비부서 책임자 - 안전조치확인
	private String maintenanceDeptCheckUserId;

	// 정비부서 입회자 - 안전조치확인
	private String maintenanceDeptEntryUserId;

	// 작업완료시간
	private String workCompleteTime;

	// 작업완료 입회자/확인자
	private String workCompleteEntryUserId;

	// 작업완료 작업자
	private String workCompleteWorkUserId;

	// 발급자 부서코드
	private String issuedDeptCd;
	
	// 발급자 부서 + 사용자
	private String issuedDeptUserName;
	
	// 발급자 부서명
	private String issuedDeptName;

	// 발급자 ID
	private String issuedUserId;
	
	// 발급자명
	private String issuedUserName;

	// 승인자 부서코드
	private String approvalDeptCd;

	// 승인자 ID
	private String approvalUserId;

	// 관련부서 협조자1 부서코드
	private String relationCooperation1DeptCd;

	// 관련부서 협조자1 ID
	private String relationCooperation1UserId;

	// 관련부서 협조자2 부서코드
	private String relationCooperation2DeptCd;

	// 관련부서 협조자2 ID
	private String relationCooperation2UserId;

	// 작업업체 코드
	private String vendorCd;
	
	// 작업업체명
	private String vendorName;

	// 연장작업 여부
	private String overWorkFlag;

	// PSM 관련 여부
	private String psmFlag;

	// MOC 일련번호
	private String sopMocId;

	// 작업위험성평가_작성자 ID
	private String assessWriteUserId;

	// 작업위험성평가_승인자 ID
	private String assessApprovalUserId;
	
	// 작업허가요청
	private String swpWorkRequestCd;
	private String swpWorkRequestName;
	private String swpWorkRequestType;

	// 반려사유
	private String returnRemark;
	
	// 업체작성여부
	private String vendorFlag;
	
	// 보충작업명 (, 구분자)
	private String supplementWorkTypeNames;

	// 보충작업 목록
	private List<SupplementWorkModel> supWorks;
	
	// [삭제] 보충작업 목록
	private List<SupplementWorkModel> deleteSupWorks;
	
	// 조치항목결과 목록
	private List<WorkCheckResultModel> checkResults;
	private List<WorkCheckResultModel> deleteCheckResults;
	
	// 가스농도 목록
	private List<Map<String, Object>> gases;
	
	// 가스농도측정 목록
	private List<GasCheckModel> gasChecks;
	
	// [삭제] 가스농도측정 목록
	private List<GasCheckModel> deleteGasChecks;
	
	// [삭제] 가스농도측정치 목록
	private List<GasCheckValueModel> deleteGasCheckVals;
	
	// 작업위치 목록
	private List<WorkMapResultModel> maps;
	
	// [삭제] 작업위치 목록
	private List<WorkMapResultModel> deleteMaps;
	
	// 작업자 목록
	private List<WorkPermitWorkerModel> workers;
	
	// [삭제] 작업자 목록
	private List<WorkPermitWorkerModel> deleteWorkers;
	
	// 작업위험성평가 목록
	private List<WorkSopAssessmentModel> assessments;
	
	// [삭제] 작업위험성평가 목록
	private List<WorkSopAssessmentModel> deleteAssessments;
	
	// 연장 목록
	private List<WorkOverResultModel> overs;
	
	// [삭제] 연장 목록
	private List<WorkOverResultModel> deleteOvers;
	
	// 보호구 목록
	private List<WorkProtectiveGearModel> protectiveGears;
	
	// [삭제] 보호구 목록
	private List<WorkProtectiveGearModel> deleteProtectiveGears;
	
	// 작업계획 일련번호
	private String workPlanId;
}
