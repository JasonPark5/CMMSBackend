package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 결재요청
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalRequestModel extends BaseModel {
	// 결재요청번호
	private String sysApprovalRequestId;

	// 결재유형코드
	private String approvalTypeCd;
	private String approvalTypeName;

	// 결재요청명
	private String approvalRequestName;

	// 결재상태
	private String approvalStatusCd;
	private String approvalStatusName;

	// 결재화면 파라미터
	private String approvalParam;
	private String approvalUrl;
	
	private String requestDt;

	private String signatureFlag;

	// 결재업무일련번호
	private String approvalConnId;
}