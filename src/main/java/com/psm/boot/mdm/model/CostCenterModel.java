package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class CostCenterModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 코스트센터 일련번호
	private String costCenterCd;
	private String costCenterNo;

	// 코스트센터 명
	private String costCenterName;

	// 정비업무 여부
	private String maintenanceFlag;

	// 구매업무 여부
	private String purchaseFlag;

	// 사용여부
	private String useFlag;
	
	private String costTotal;
}
