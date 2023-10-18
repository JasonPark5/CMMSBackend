package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.wod.model.WorkOrderResultBreakdownCodeModel;
import lombok.Data;

import java.util.List;

@Data
public class EquipmentBreakdownModel extends BaseModel {
	// 고장일련번호
	private String equipmentBreakdownId;
	private String workResultBreakdownId;

	// 설비코드
	private String equipmentCd;
	private String equipmentName;

	// 고장여부
	private String breakdownFlag;

	private String breakdownStartDtm;
	// 고장 시작일
	private String breakdownStartDt;

	// 고장 시작시간
	private String breakdownStartTime;

	private String breakdownEndDtm;
	// 고장 종료일
	private String breakdownEndDt;

	// 고장 종료시간
	private String breakdownEndTime;

	// 고장 지속시간
	private Float breakdownTime;
	private Float breakdownMttf;

	// 추가조치사항
	private String remark;
	private String breakRemark;

	private String isUpdate;
	private Boolean disable;

	private List<EquipmentBreakdownCodeModel> causeList;
	private List<EquipmentBreakdownCodeModel> phenomenonList;
	private List<EquipmentBreakdownCodeModel> actionList;

	private String[] causes;
	private String[] phenomenons;
	private String[] actions;
}
