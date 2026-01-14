package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class EquipmentCriteria extends ParamModel {	
	// 설비코드
	private String equipmentCd;
	private String[] equipmentCds;
	private String equipmentNo;

	// 사업장코드
	private String plantCd;
	private String deptCd;

	// 설비분류
	private String equipmentTypeCd;
	// 단위공정
	private String subProcessCd;

	// 등급
	private String grade;
	private String target;
	private String recordNo;
	
	private String discardFlag;
	
	private String lawEquipmentFlag;

	private String equipmentBreakdownId;


	// 설비명
	private String equipmentName;

	private String equipInspectionTypeCd;

	private String inspectionCycleCd;

	private String managementDepts;

	private String hazardousFlag;
	private String funcLocationCd;

	private String userId;
	private String breakdownStartDt;
	private String breakdownStartTime;

	private String workResultBreakdownId;
	public String groupId;
	public String materialCd;

	// 설비상태 (가동중, 비가동, 폐기)
	private String equipmentStatusCd;
	private String equipmentStatusName;
}