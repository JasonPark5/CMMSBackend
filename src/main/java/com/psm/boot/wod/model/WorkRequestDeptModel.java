package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkRequestDeptModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;
	// 작업요청 일련번호
	private String woRequestId;

	// 작업 부서
	private String deptCd;
	private String deptName;
}
