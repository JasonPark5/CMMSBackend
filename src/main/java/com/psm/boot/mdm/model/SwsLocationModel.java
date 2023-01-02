package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsLocationModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSwsId;

	// 작업관련 기능위치
	private String funcLocationCd;
	private String funcLocationName;
}
