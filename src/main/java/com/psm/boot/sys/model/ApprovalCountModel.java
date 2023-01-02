package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 결재건수
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ApprovalCountModel extends BaseModel {
	private int apprCnt1; // 결재
	private int apprCnt2; // 합의
	private int apprCnt3; // 확인
	private int apprCnt4; // 회람(최근 7일)
}