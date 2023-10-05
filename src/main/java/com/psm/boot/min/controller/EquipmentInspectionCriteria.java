package com.psm.boot.min.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class EquipmentInspectionCriteria extends ParamModel {

	private String plantCd;
	private String inspectionCycleCd;
	private String equipmentCheckTypeCd;
	private String managementDepts;
	private String grade;
	private String year;
	private String[] relatedLawList;
	private String equipmentCd;
	private String minEquipmentCheckId;
	private String checkDate;
	private String checkStatusCd;
	private String equipmentCheckKindCd;
	private String noPlanResultEnrollFlag;
	private String startYmd;
	private String endYmd;
	private String startSchYmd;
	private String endSchYmd;
	private String equipmentTypeCd;
	private String month;

	private String targetYn;
	private String recentStartInspectionDate;
	private String recentEndInspectionDate;
	private String recentStartSelfDate;
	private String recentEndSelfDate;
	private String selfCycleCd;

	private String cbmFlag;

	private String workDeptCd;
	private String imprFlag;
	private String[] plantDts;

}