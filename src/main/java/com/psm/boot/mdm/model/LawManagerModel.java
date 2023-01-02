package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class LawManagerModel extends BaseModel {
	// 법 담당자 번호
	private String mdmLawManagerId;

	// 법령ID
	private String lawId;
	private String lawName;

	// 담당자 id
	private String userId;
	private String userName;
}
