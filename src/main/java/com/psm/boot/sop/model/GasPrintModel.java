package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class GasPrintModel extends BaseModel {
	// 가스번호
	private String sopGasId;

	// 가스항목명
	private String gasName;

	// 안전기준
	private String safetyStandards;

	private String separator;
}
