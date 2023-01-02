package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SopMmModel extends BaseModel {
	private String mdmSopMmCd;
	// 안전작업 표준 일련번호
	private String mdmSopId;

	// 설비기계 구분 코드 코드
	private String equipMachineTypeCd;
	private String equipMachineTypeName;

	// 설비기계 코드_설비코드 또는 기계기구코드
	private String equipMachineCd;
	private String equipmentNo;

	private String equipMachineName;
}
