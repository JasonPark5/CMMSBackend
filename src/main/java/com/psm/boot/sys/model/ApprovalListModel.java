package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 결재목록
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalListModel extends BaseModel {
	private String sysApprovalRequestId;
	private String approvalTypeCd;
	private String approvalTypeName;
	private String approvalRequestName;
	private String approvalStatusCd;
	private String approvalStatusName;
	private String approvalParam;
	private String approvalUrl;
	private String approvalKindCd;
	private String approvalKindName;
	private String approvalUserId;
	private String approvalUserName;
	private int approvalLineNo;
	private String requestDt;
	private String reqUserName;
	private String reqDeptName;
}