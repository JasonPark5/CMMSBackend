package com.psm.boot.mdm.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.sys.model.CodeMstModel;

import lombok.Data;

@Data
public class EquipmentModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 설비유형 코드
	private String equipmentTypeCd;
	private String equipmentTypeName;
	
	private String equipGradeCd;
	private String equipGradeName;

	// 설비코드
	private String equipmentCd;
	private String equipmentNo;
	private String equipmentNum;

	// 설비명
	private String equipmentName;

	private String upEquipmentCd;
	private String upEquipmentName;

	// 코스트센터
	private String costCenterCd;
	private String costCenterNo;
	private String costCenterName;

	// 단위공정
	private String subProcessCd;
	private String subProcessName;
	private String processName;
	private List<CodeMstModel> processCds;

	// 관리부서
	private String managementDepts;
	private String managementDeptName;

	// 설비위치
	private String equipmentLocation;
	// 기능위치 코드
	private String funcLocationCd;
	// 기능위치 명
	private String funcLocationName;

	// 설치일자
	private String installDate;

	// 설치업체
	private String installVendor;
	private String installVendorName;

	// 가동일자
	private String opertationDate;

	// 검사합격번호
	private String checkPassNo;

	// 합격일자
	private String checkPassDate;

	// 폐기여부
	private String discardFlag;
	private String discardFlagName;

	// 폐기일자
	private String discardDate;

	// PSM 대상 여부
	private String psmFlag;

	// 법정설비 여부
	private String lawEquipmentFlag;

	// 수량
	private int amount;

	// 법정점검 주기
	private String inspectionCycleCd;
	private String inspectionCycleName;

	// 자체정비 주기
	private String pmCycleCd;
	private String pmCycleName;

	// 관련법규
	private String relatedLaws;
	private String relatedLawsName;

	// 운전정비 여부메ㅔ
	private String operFlag;

	// 예방정비 여부
	private String pmFlag;

	// 예지정비 여부
	private String predictiveFlag;

	// 고장정비 여부
	private String cmFlag;

	// 최근 점검일자
	private String recentInspectionDate;
	private String recentMaintainDate;
	private String recentSelfDate;

	// 유지보수업체
	private String outsourcingVendor;

	private String selfCycleCd;
	private String selfCycleName;

	private String hazardousFlag;

	private String maintenVendorCd;
	private String maintenVendorName;

	private String holidayFlag;
	private String operateTime;
	private String planNonOperate;

	// 일련번호 키
	private String groupId;

	// 시스템 리비전번호
	private int sysRevision = 1;

	// 리비전번호
	private String revisionNum;

	// 개정 변경내용
	private String revisionContent;

	private String revisionFlag;

	private String operationStartDate;
	private String endDate;

	// 경과시간
	private String lapseTime;

	// 총 가동시간
	private String operationSumTime;

	// 가동률
	private String operationPercent;

	private String revSumTime;


	private List<EquipmentOperTimeModel> revEquipList;

	private List<EquipmentOperationModel> operationList;
	private List<EquipmentOperationModel> deleteOperationList;

	private List<EquipmentBreakdownModel> breakList;
	private List<EquipmentBreakdownModel> deleteBreakList;
	
	private String equipTotal;
	
	private String materialCd;

	// 설비상태 (가동중, 비가동, 폐기)
	private String equipmentStatusCd;
	private String equipmentStatusName;
}
