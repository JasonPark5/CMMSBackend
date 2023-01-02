package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkPermitWorkerModel extends BaseModel {
	// 안전작업허가서_작업자 일련번호
	private String sopWorkerId;

	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 소속명
	private String belongName;

	// 작업업체 코드
	private String vendorCd;

	// 부서코드
	private String deptCd;

	// 직원 일련번호
	private String vendorUserCd;

	// 사용자id (현업인 경우)
	private String userId;

	// 작업자명
	private String workerName;
	
	// 직책명
	private String jobName;
	
	// 생년월일
	private String birthDate;
}
