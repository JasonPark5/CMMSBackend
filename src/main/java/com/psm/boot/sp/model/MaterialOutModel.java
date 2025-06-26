package com.psm.boot.sp.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class MaterialOutModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 정비자재 출고이력 일련번호
	private String materialOutCd;
	
	// 작업결과 일련번호
	private String workResultId;

	// 정비자재 일련번호
	private String materialCd;
	private String materialName;

	private String equipmentCd;
	private String equipmentNo;
	private String equipmentName;

	// 출고일
	private String outDt;

	// 작업명
	private String workOrderName;
	
	// WO 코드
	private String workOrderCd;

	// 출고수량
	private float outStock;

	private String remark;

	private String workPlanId;
	private String woWorkPlanStepCd;
	private String woRequestId;
	private String materialUnitName;
}
