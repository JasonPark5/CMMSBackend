package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanMaterialModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	// 작업계획일련번호
	private String workPlanWorkId;

	// 작업자재 일련번호
	private String materialCd;
	private String materialNo;
	private String materialName;

	private String equipmentCd;
	private String equipmentNo;
	private String equipmentName;

	// 작업자재 용도
	private String materialDesc;

	// 단가
	private int unitPrice;
	private String unitPriceStr;

	// 수량
	private int unitEa;

	// 소계
	private int priceCost;
	private String priceCostStr;

	private String workOprTypeName;
	private String workPlanWorkName;
	private String sortOrder;
	private String workDtsStr;
}
