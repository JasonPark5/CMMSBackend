package com.psm.boot.wod.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderResultModel extends BaseModel {
	// 사업장코드
	private String plantCd;

	// 작업지시번호
	private String workPlanId;

	// 작업 유형코드
	private String woWorkTypeCd;
	private String woWorkTypeName;

	// 고장분류코드
	private String woTroubleTypeCd;
	private String woTroubleTypeName;

	// 고장코드
	private String woTroubleCd;
	private String woTroubleName;

	// 작업내용
	private String remark;

	// 실제 시작일
	private String resultStartDt;

	// 실제 시작시간
	private String resultStartTime;

	// 실제 완료일
	private String resultEndDt;

	// 실제 종료시간
	private String resultEndTime;
	
	private List<WorkOrderResultMaterialModel> workOrderResultMaterials;
	private List<WorkOrderResultServiceModel> workOrderResultServices;
	private List<WorkOrderResultToolModel> workOrderResultTools;
	private List<WorkOrderResultWorkerModel> workOrderResultWorkers;
}
