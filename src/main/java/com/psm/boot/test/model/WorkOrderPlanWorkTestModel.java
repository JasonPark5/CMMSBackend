package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.wod.model.*;
import lombok.Data;

import java.util.List;

@Data
public class WorkOrderPlanWorkTestModel extends BaseModel {
	// 정비오더 일련번호
	private String workPlanId;

	// 작업계획 일련번호
	private String workPlanWorkId;

	// 작업내용
	private String workPlanWorkName;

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
	private String workpermitTypeNames;

	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 위험요인
	private String workRiskFactors;
	private String workRiskFactorNames;

	// 협력업체
	private String vendorCd;
	private String vendorName;

	private String workHolidayFlag;

	private String workDeptVendorName;

	private String materialNames;
	private String vendorNames;

	// 협력업체 작업인원
	private int vendorWorkerCnt;
	
	private String[] workUsers;

	private String remark;

	private String termTm;

	// 작업 시작일 최소값, 종료일 최대값
	private String workStartDtMin;
	private String workEndDtMax;

	private List<WorkOrderPlanMaterialModel> materialList;
	private List<WorkOrderPlanMaterialModel> deleteMaterialList;
	private List<WorkOrderPlanServiceModel> serviceList;
	private List<WorkOrderPlanServiceModel> deleteServiceList;
	private List<WorkOrderPlanToolModel> toolList;
	private List<WorkOrderPlanToolModel> deleteToolList;
	private List<WorkOrderPlanSpareModel> spareList;
	private List<WorkOrderPlanSpareModel> deleteSpareList;
	private List<WorkOrderPlanWorkerModel> workerList;
	private List<WorkOrderPlanWorkerModel> deleteWorkerList;
}
