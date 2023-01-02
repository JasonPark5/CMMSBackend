package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkProtectiveGearModel extends BaseModel {
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 보호구 코드
	private String sopProtectiveGearCd;
}
