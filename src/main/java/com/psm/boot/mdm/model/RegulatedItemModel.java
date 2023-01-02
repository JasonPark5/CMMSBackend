package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class RegulatedItemModel extends BaseModel {
	// 규제항목 코드
	private String regulatedItemCd;
	// 규제항목 명
	private String regulatedItemName;

	// 규제법규 코드
	private String regulationBillCd;
	private String regulationBillName;


	// 규제 설명
	private String regulationDesc;

	// 사용여부
	private String useFlag;
	private String vals;
	private String nationFlag;
	private String nationFlagName;
}
