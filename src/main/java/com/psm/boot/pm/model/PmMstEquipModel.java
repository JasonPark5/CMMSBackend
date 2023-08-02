package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class PmMstEquipModel extends BaseModel {
	// PM 마스터 일련번호
	private String pmMstId;

	private String equipmentNo;
	// 대상설비 일련번호
	private String equipmentCd;
	private String equipmentName;
	// 기능위치 코드
	private String funcLocationCd;
	// 기능위치 명
	private String funcLocationName;
}
