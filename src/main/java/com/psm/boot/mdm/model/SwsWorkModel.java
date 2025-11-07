package com.psm.boot.mdm.model;

import com.aspose.cad.internal.B.S;
import com.psm.boot.base.model.BaseModel;

import com.psm.boot.wod.model.WorkOrderPlanMaterialModel;
import com.psm.boot.wod.model.WorkOrderPlanServiceModel;
import lombok.Data;

import java.util.List;

@Data
public class SwsWorkModel extends BaseModel {
	// 정비오더 일련번호
	private String mdmSwsId;

	// 작업계획 일련번호
	private String mdmSwsWorkId;

	// 작업내용
	private String mdmSwsWorkName;

	// 순번
	private int sortOrder;

	// 작업제어구분
	private String workOprTypeCd;
	private String workOprTypeName;

	// 작업허가서 종류
	private String workpermitTypes;

	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 위험요인
	private String workRiskFactors;

	// 작업부서
	private String workDeptCd;
	private String workDeptName;

	// 협력업체
	private String vendorCd;
	private String vendorName;

	// 협력업체 작업인원
	private int vendorWorkerCnt;

	private String materialNames;
	private String vendorNames;
	private String workpermitTypeNames;

	private String termTm;

	private List<SwsMaterialModel> materialList;
	private List<SwsMaterialModel> deleteMaterialList;
	private List<SwsServiceModel> serviceList;
	private List<SwsServiceModel> deleteServiceList;
	private List<SwsToolModel> toolList;
	private List<SwsToolModel> deleteToolList;
	private List<SwsWorkerModel> workerList;
	private List<SwsWorkerModel> deleteWorkerList;
}
