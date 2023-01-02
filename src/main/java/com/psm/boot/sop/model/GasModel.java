package com.psm.boot.sop.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class GasModel extends BaseModel {
	// 가스번호
	private String sopGasId;

	// 사업장 코드
	private String plantCd;
	
	// 사업장명
	private String plantName;

	// 가스항목명
	private String gasName;

	// 안전기준
	private String safetyStandards;

	// 사용여부
	private String useFlag;

	// 가스별 사용 작업구분 목록
	private List<GasHasWorkTypeModel> workTypes;
}
