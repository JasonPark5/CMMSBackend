package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsWorkerModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSwsId;
	private String mdmSwsWorkerId;

	private String jobKindCd;
	private String jobKindName;
	private String jobKindGradeCd;
	private String jobKindGradeName;

	// 예상 소요시간
	private String termTm;
}
