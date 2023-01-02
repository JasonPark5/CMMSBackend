package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderResultServiceModel extends BaseModel {
	// 작업지시번호
	private String workPlanId;

	// 용역업체 일련번호
	private String vendorCd;
	private String vendorName;

	// 작업내용
	private String workContents;

	// 예상 투입인원
	private int manCnt;

	// 용역비용
	private int priceCost;
}
