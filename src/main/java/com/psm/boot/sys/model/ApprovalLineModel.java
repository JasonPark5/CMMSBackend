package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.InputStream;

/**
 * 결재타입관리
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalLineModel extends BaseModel {
	// 결재요청번호 SEQ
	private String sysApprovalRequestId;

	// 결재선 순번
	private int approvalLineNo;
	private int approvalLineGrp;

	// 결재유형(AKC0000001 : 상신, AKC0000002 : 합의, AKC0000003 : 결재, AKC0000004 : 확인, AKC0000009 : 회람)
	private String approvalKindCd;
	private String approvalKindName;

	// 결재자 ID
	private String approvalUserId;
	private String approvalUserName;
	private String deptName;

	private String approvalTransferUserId;

	// 결재일시
	private String approvalDt;

	// 결재상태코드
	private String approvalStatusCd;
	private String approvalStatusName;

	private String returnReason;

	// 전자서명
	private String electronSignature;
	// 출력용
	private InputStream signStream;

	private boolean draggable;

	private String approvalTypeCd;
}