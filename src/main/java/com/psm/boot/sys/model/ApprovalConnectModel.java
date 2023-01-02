package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 결재현황-업무연결
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalConnectModel extends BaseModel {
	// 결재요청번호
	private String sysApprovalRequestId;

	// 결재유형코드
	private String approvalTypeCd;

	// 결재업무일련번호
	private String approvalConnId;
}