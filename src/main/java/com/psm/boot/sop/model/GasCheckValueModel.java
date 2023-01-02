package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class GasCheckValueModel extends BaseModel {
	// 가스농도측정번호
	private String sopGasCheckId;

	// 가스번호
	private String sopGasId;

	// 측정치
	private String measurement;
}
