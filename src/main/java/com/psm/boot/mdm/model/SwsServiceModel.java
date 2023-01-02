package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsServiceModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSwsId;

	// 용역업체 일련번호
	private String mdmSwsVendorCd;
	private String vendorName;

	// 작업내용
	private String workContents;

	// 예상 투입인원
	private int manCnt;
}
