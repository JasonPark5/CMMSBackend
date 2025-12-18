package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

import java.util.List;

@Data
public class WorkOrderResultWorkModel extends BaseModel {
	// 작업결과번호
	private String workResultId;
	private String workPlanId;

	// 작업결과 작업계획일련번호
	private String workResultWorkId;
	private String workPlanWorkId;

	// 작업내용
	private String workResultWorkName;

	// 순번
	private int sortOrder;

	private String workDeptCd;
	private String workDeptName;
	// 작업제어구분
	private String workOprTypeCd;
	private String workOprTypeName;

	// 작업 시작일
	private String workStartDt;

	// 작업 종료일
	private String workEndDt;
	
	private String[] workDts;
	
	private String workDtsStr;

	// 작업허가서 종류
	private String workpermitTypes;

	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 위험요인
	private String workRiskFactors;

	// 협력업체
	private String vendorCd;

	private String workHolidayFlag;

	// 협력업체 작업인원
	private int vendorWorkerCnt;
	
	private String[] workUsers;

	private String materialNames;
	private String vendorNames;
	private String workpermitTypeNames;

	private String reciptFlag;
	private String remark;
	private String termTm;

	private int dailyCompleteCnt;
	private int dailyAllCnt;

	private List<WorkOrderResultMaterialModel> materialList;
	private List<WorkOrderResultMaterialModel> deleteMaterialList;
	private List<WorkOrderResultServiceModel> serviceList;
	private List<WorkOrderResultServiceModel> deleteServiceList;
	private List<WorkOrderResultToolModel> toolList;
	private List<WorkOrderResultToolModel> deleteToolList;
	private List<WorkOrderResultSpareModel> spareList;
	private List<WorkOrderResultSpareModel> deleteSpareList;
	private List<WorkOrderResultWorkerModel> workerList;
	private List<WorkOrderResultWorkerModel> deleteWorkerList;
}
