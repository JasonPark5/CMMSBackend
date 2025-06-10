package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 결재이양
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalTransferModel extends BaseModel {
	// 결재이양자 일련번호
	private String sysApprovalTransferId;

	// 사용자 ID
	private String userId;

	// 결재이양자
	private String transferUserId;
	private String transferUserName;
	private String transferUserDeptCd;
	private String transferUserDeptName;
	private String transferUserJobName;
	private String transferUserSpotName;

	// 무제한여부
	private String foreverFlag;

	// 결재이양 시작일자
	private String transferStartDt;

	// 결재이양 종료일자
	private String transferEndDt;
}