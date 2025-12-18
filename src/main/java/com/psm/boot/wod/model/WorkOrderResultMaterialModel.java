package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderResultMaterialModel extends BaseModel {
	// 작업결과번호
	private String workResultId;
	private String workPlanId;

	// 작업결과 작업계획일련번호
	private String workResultWorkId;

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

	// 수량
	private int unitEa;

	// 소계
	private int priceCost;

	private String workOprTypeName;
	private String workResultWorkName;
	private String sortOrder;
	private String workDtsStr;
}
