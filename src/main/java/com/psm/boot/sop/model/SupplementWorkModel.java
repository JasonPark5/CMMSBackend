package com.psm.boot.sop.model;

import java.util.List;
import java.util.Map;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SupplementWorkModel extends BaseModel {
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 보충작업구분
	private String supplementWorkTypeCd;
	
	// 보충작업구분
	private String supplementWorkTypeName;

	// 작업 신청번호_방사선, 고소, 중장비
	private String workProposalNo;

	// 작업장소_방사선, 고소, 중장비
	private String workLocation;

	// 작업개요_고소, 방사선,굴착, 중장비
	private String workSummary;

	// 발급자 부서코드
	private String issuedDeptCd;

	// 발급자 ID
	private String issuedUserId;

	// 승인자 부서코드
	private String approvalDeptCd;

	// 승인자 ID
	private String approvalUserId;

	// 정비부서 책임자 - 안전조치확인
	private String maintenanceDeptCheckUserId;

	// 정비부서 입회자 - 안전조치확인
	private String maintenanceDeptEntryUserId;

	// 관려부서 협조자1 부서코드
	private String relationCooperation1DeptCd;

	// 관련부서 협조자1 ID
	private String relationCooperation1UserId;

	// 관려부서 협조자2 부서코드
	private String relationCooperation2DeptCd;

	// 관련부서 협조자2 ID
	private String relationCooperation2UserId;

	// 특별요구사항
	private String specialRequirements;

	// (밀폐)장치명
	private String closeMachine;

	// (밀폐)출입사유
	private String closeEntryResaon;
	
	// (밀폐)출입자명_구분자이용 복수등록
	private String closeEntryUserIds;

	// (밀폐)출입자명_구분자이용 복수등록
	private String closeEntryUserNames;

	// (밀폐)예상위험
	private String closeExpectedRisk;

	// (정전)차단기기
	private String blackoutCircuitBreaker;

	// (정전)차단기 번호
	private String blackoutCircuitBreakerNo;

	// (정전)전원복구 요청자
	private String blackoutPowerRecoveryRequestUserId;

	// (정전)전원복구 시간
	private String blackoutPowerRecoveryTime;

	// (정전)차단확인자(전기)
	private String blackoutElectricBlockUserId;

	// (정전)차단확인자(정비)
	private String blackoutMaintenanceBlockUserId;
	
	// (굴착)스케치
	private String sketchSrc;

	// (방사선)방사능 책임자
	private String radiationResponsibleUserId;

	// (중장비)안전조치 확인자
	private String heavyEquipSafetyCheckUserId;

	// (중장비)장비관리 책임자
	private String heavyEquipManageUserId;

	// (중장비)운전원
	private String heavyEquipDriveUserId;

	// (중장비) 감독 요구사항
	private String heavyEquipDirectorRequirements;

	// (중장비)요청부서 요구사항
	private String heavyEquipRequireDeptRequirements;

	// (중장비) 지원부서 요구사항
	private String heavyEquipSupportDeptRequirements;
	
	// (중장비) 신호수
	private String heavySignalMan;
	
	// (중장비) 중장비종류
	private String heavyType;
	
	// 조치항목결과 목록
	private List<WorkCheckResultModel> checkResults;
	
	// 조치항목결과 목록
	private List<WorkCheckResultModel> deleteCheckResults;
	
	// 조치항목결과 목록
	private List<Map<String, Object>> gases;
	
	// 가스농도측정 목록
	private List<GasCheckModel> gasChecks;
	
	// [삭제] 가스농도측정 목록
	private List<GasCheckModel> deleteGasChecks;
	
	// [삭제] 가스농도측정치 목록
	private List<GasCheckValueModel> deleteGasCheckVals;
}
