package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class ImprovementActionUserModel extends BaseModel {
	// 개선 일련번호
	private String sopImprovementId;

	// 조치부서_조치부서는 변경가능
	private String actionDeptCd;

	// 조치부서_조치부서는 변경가능
	private String actionDeptName;

	// 조치자
	private String actionUserId;

	// 조치자
	private String actionUserName;
	
	private String actionDeptUserName;
}
