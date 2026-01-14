package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanServiceModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	// 작업계획일련번호
	private String workPlanWorkId;

	// 용역업체 일련번호
	private String vendorCd;
	private String vendorName;

    // 작업설비
    private String equipmentCd;

	// 작업내용
	private String workContents;

	// 작업일
	private String workDt;

	// 수량
	private int manCnt;

	// 단가
	private int priceCost;
	private String priceCostStr;

	// 원가요소
	private String costFactorCd;
	private String costFactorName;

	// 인건비
	private int manCost;
	private String manCostStr;

	// 자재비
	private int materialCost;
	private String materialCostStr;

	// 합계
	private int sumCost;
	private String sumCostStr;

	private String workOprTypeName;
	private String workPlanWorkName;
	private String sortOrder;
	private String workDtsStr;
}
