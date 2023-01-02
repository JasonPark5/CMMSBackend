package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class CheckItemModel extends BaseModel {
	// 점검항목 일련번호
	private String sopCheckItemId;

	// 사업장 코드
	private String plantCd;
	
	// 사업장명
	private String plantName;

	// 일반/화기 + 보충작업
	private String sopWorkTypeCd;
	
	// 일반/화기 + 보충작업명
	private String sopWorkTypeName;

	// 점검항목명
	private String checkItemName;

	// 체크항목 종류
	private String sopCheckItemKindCd;

	// 체크항목 종류명
	private String sopCheckItemKindName;

	// 사용여부
	private String useFlag;

	// 순번
	private int sortOrder;
}
