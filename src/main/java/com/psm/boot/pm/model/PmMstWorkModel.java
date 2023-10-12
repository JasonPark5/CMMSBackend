package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class PmMstWorkModel extends BaseModel {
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

	private List<PmMstMaterialModel> materialList;
	private List<PmMstMaterialModel> deleteMaterialList;
	private List<PmMstServiceModel> serviceList;
	private List<PmMstServiceModel> deleteServiceList;
	private List<PmMstToolModel> toolList;
	private List<PmMstToolModel> deleteToolList;
	private List<PmMstWorkerModel> workerList;
	private List<PmMstWorkerModel> deleteWorkerList;

}
