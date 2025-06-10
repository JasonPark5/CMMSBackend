package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalCriteria extends ParamModel {
	private String approvalTypeCd;
	private String approvalUserId;
	private String approvalKindCd;
	private String passFlag;
	private String passFlagKindCd;
	private String sysApprovalRequestId;
	private String approvalStatusCd;
	private String startYmd;
	private String endYmd;
	private String approvalType;
	private String foreverFlag;
	private String useFlag;
	private String userId;
	private String approvalConnId;

	public ApprovalCriteria() {
	}

	public ApprovalCriteria(String sysApprovalRequestId) {
		this.sysApprovalRequestId = sysApprovalRequestId;
	}
}