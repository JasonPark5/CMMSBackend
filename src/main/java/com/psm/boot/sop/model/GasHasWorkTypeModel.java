package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class GasHasWorkTypeModel extends BaseModel {
	// 가스번호
	private String sopGasId;

	// 가스농도 허가서/작업구분
	private String sopWorkTypeCd;
}
