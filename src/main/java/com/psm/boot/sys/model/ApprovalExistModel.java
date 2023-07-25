package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 결재요청
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalExistModel extends BaseModel {
	private String sysApprovalRequestId;
	private String approvalUserId;
	private String userName;
	private String spotName;
	private String deptName;
}