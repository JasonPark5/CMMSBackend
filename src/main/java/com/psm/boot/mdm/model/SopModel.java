package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SopModel extends BaseModel {
	private int idx;
	// 안전작업 표준 일련번호
	private String mdmSopId;

	// 사업장코드
	private String plantCd;
	private String plantName;

	// 단위공정 코드
	private String subProcessCd;
	private String processName;

	// 안전작업 표준 번호
	private String sopNo;

	// 세부공정(작업) 명
	private String sopName;

	// 개정번호
	private int revNo;

	// 개정사유
	private String revReason;

	// 적용범위
	private String applyRange;

	// 목적
	private String purpose;

	// 위험등급 1 ~ 5등급
	private String hazardGradeCd;
	private String hazardGradeName;

	// 작업유형 : 특별안전, 일반안전, 단순일상
	private String workTypeCd;
	private String workTypeName;

	// 작업형태 : Gas, 고소, 굴착/매설, 방사선, 전기, 지게차, 기타
	private String workKindCd;
	private String workKindName;

	// 작업구분 : Set-up, PM, BM, Part교체, 기타
	private String workClassCd;
	private String workClassName;

	// 작업자
	private String workerName;

	// 관리부서 복수
	private String managementDepts;
	private String managementDepts2;

	// 안전보호구
	private String saftyShied;

	// 안전주의사항
	private String saftyCaution;

	// 사용여부
	private String useFlag;

	// 일련번호 키
	private String groupId;

	// 시스템 리비전번호
	private int sysRevision = 1;

	// 리비전번호
	private String revisionNum;

	// 개정 변경내용
	private String revisionContent;
	
	private String revisionFlag;
}
