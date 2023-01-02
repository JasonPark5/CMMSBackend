package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;
import net.sf.jasperreports.engine.JRDataSource;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

@Data
public class SupplementWorkPrintModel extends BaseModel {
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 사업장 코드
	private String plantCd;

    // 허가서 구분_화기/일반
    private String permitTypeCd;

	// 허가번호_(YYYYMMDD-01)
	private String permitNo;
	
	// 신청인 부서명
	private String applicationDeptName;
	
	// 신청인 직책명
	private String applicationJobName;
	
	// 신청인명
	private String applicationUserName;

	// 허가일자
	private String permitDate;
	
	// 작업시작시간
	private String workStartTime;
	
	// 작업종료시간
	private String workEndTime;

	// 작업장소
	private String workLocation;

    // 설비명_장치번호
    private String equipmentNo;
	
	// 설비명_설비마스터명
	private String equipmentName;

	// 작업개요
	private String workSummary;

	// 특별요구사항
	private String specialRequirements;
	
	// 조치사항
	private String actionRemark;

	// 작업완료시간
	private String workCompleteTime;

	// 작업완료 입회자/확인자
	private String workCompleteEntryUserName;

	// 작업완료 작업자
	private String workCompleteWorkUserName;

	// 보충작업구분
	private String supplementWorkTypeCd;
	
	// 보충작업구분
	private String supplementWorkTypeName;

	// 작업 신청번호_방사선, 고소, 중장비
	private String workProposalNo;

	// 발급자 부서코드
	private String issuedDeptCd;
	private String issuedDeptName;
	private String issuedJobName;

	// 발급자 ID
	private String issuedUserId;
	private String issuedUserName;

	// 승인자 부서코드
	private String approvalDeptCd;
	private String approvalDeptName;
	private String approvalJobName;
	// 승인자 ID

	private String approvalUserId;
	private String approvalUserName;

	// 정비부서 책임자 - 안전조치확인
	private String maintenanceDeptCheckUserId;
	private String maintenanceDeptCheckUserName;

	// 정비부서 입회자 - 안전조치확인
	private String maintenanceDeptEntryUserId;
	private String maintenanceDeptEntryUserName;

	// 관려부서 협조자1 부서코드
	private String relationCooperation1DeptCd;
	private String relationCooperation1DeptName;

	// 관련부서 협조자1 ID
	private String relationCooperation1UserId;
	private String relationCooperation1UserName;
	private String relationCooperation1JobName;

	// 관려부서 협조자2 부서코드
	private String relationCooperation2DeptCd;
	private String relationCooperation2DeptName;

	// 관련부서 협조자2 ID
	private String relationCooperation2UserId;
	private String relationCooperation2UserName;
	private String relationCooperation2JobName;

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
	private String blackoutPowerRecoveryRequestUserName;

	// (정전)전원복구 시간
	private String blackoutPowerRecoveryTime;

	// (정전)차단확인자(전기)
	private String blackoutElectricBlockUserId;
	private String blackoutElectricBlockUserName;

	// (정전)차단확인자(정비)
	private String blackoutMaintenanceBlockUserId;
	private String blackoutMaintenanceBlockUserName;

	// (방사선)방사능 책임자
	private String radiationResponsibleUserId;
	private String radiationResponsibleUserName;

	// (중장비)안전조치 확인자
	private String heavyEquipSafetyCheckUserId;
	private String heavyEquipSafetyCheckUserName;

	// (중장비)장비관리 책임자
	private String heavyEquipManageUserId;
	private String heavyEquipManageUserName;

	// (중장비)운전원
	private String heavyEquipDriveUserId;
	private String heavyEquipDriveUserName;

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

	// (굴착) 스케치
	private String sketchSrc;
	private InputStream sketchStream;
//	// 조치항목결과 목록
//	private JRDataSource checkResultLeftSource;
//	private JRDataSource checkResultRightSource;
//
//	private JRDataSource gasDataSource;
//	private JRDataSource gasCheckDataSource;
}
