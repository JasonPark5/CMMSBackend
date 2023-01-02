package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 결재타입관리
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalTypeModel extends BaseModel {
	// 결재유형코드
	private String approvalTypeCd;

	// 결재업무명
	private String approvalTypeName;

	// 결재화면 page경로
	private String approvalUrl;

	// 결재파라메터
	private String approvalParam;

	// 결재메일내용
	private String approvalContent;

	// 사용여부
	private String useFlag;
}