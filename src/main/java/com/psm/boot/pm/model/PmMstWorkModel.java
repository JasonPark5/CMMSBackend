package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class PmMstWorkModel extends BaseModel {
	// PM 작업별 activity
	private String pmMstActivityId;

	// PM 작업 일련번호
	private String pmMstWorkId;

	// PM 마스터 일련번호
	private String pmMstId;

	// 작업내용
	private String pmMstWorkName;
	private String workPlanWorkName;

	// 순번
	private int sortOrder;

	// 작업제어구분
	private String workOprTypeCd;

	// 작업허가서 종류
	private String workpermitTypes;

	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 위험요인
	private String workRiskFactors;

	// 작업부서
	private String workDeptCd;

	// 협력업체
	private String vendorCd;

	// 협력업체 작업인원
	private int vendorWorkerCnt;

	private String workUsers;

	// 사용여부
	private String useFlag;
}
