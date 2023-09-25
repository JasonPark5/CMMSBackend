package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

import java.util.List;

@Data
public class WorkOrderResultWorkDailyModel extends BaseModel {
	// 일일작업결과 일련번호
	private String workResultDailyId;

	// 작업결과 일련번호
	private String workResultId;

	// 작업결과 작업계획일련번호
	private String workResultWorkId;

	// 작업일
	private String workDt;

	// 작업내용
	private String workContent;

	private String workOprTypeCd;
	// 작업허가서 종류
	private String workpermitTypes;

	// 작업허가서 일련번호
	private String sopWorkPermitId;
	private String permitNo;
	private String permitTypeCd;

	// 위험요인
	private String workRiskFactors;
	// 협력업체
	private String workDeptCd;
	private String workDeptName;
	// 협력업체
	private String vendorCd;
	private String vendorName;

	// 협력업체 작업인원
	private int vendorWorkerCnt;

	// 작업완료여부
	private String workEndFlag;
	
	private List<WorkOrderResultWorkerModel> workerList;
}
