package com.psm.boot.sys.model;

import java.util.ArrayList;
import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 결재요청 저장용 모델
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalRequestSaveModel extends BaseModel {
	private String sysApprovalRequestId;
	private ApprovalRequestModel approvalRequestModel;
    private List<ApprovalLineModel> approvalLineModel = new ArrayList<>() ;
	private ApprovalLineModel approvalUser;
	private ApprovalLineModel approvalNext;
	private String electronSignature;
	private ApprovalExistModel approvalExistModel;
}