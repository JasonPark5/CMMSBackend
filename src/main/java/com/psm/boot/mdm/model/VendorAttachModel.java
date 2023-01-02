package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class VendorAttachModel extends BaseModel {
	// 도급업체 첨부파일 일련번호
	private String mdmVendorAttachId;

	// 업체코드
	private String vendorCd;
	private String vendorName;

	// 업체별 첨부파일 구분 코드
	private String vendorAttachTypeCd;
	private String vendorAttachTypeName;

	// 업체 첨부파일 제목
	private String title;
	
	// 업체 첨부파일 비고
	private String remark;
}
