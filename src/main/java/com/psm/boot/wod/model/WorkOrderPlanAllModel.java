package com.psm.boot.wod.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanAllModel extends BaseModel {

	// 작업지시번호
	private String workPlanId;
	
	private List<WorkOrderPlanStepModel> workOrderPlanSteps;
	private List<WorkOrderPlanMaterialModel> workOrderPlanMaterials;
	private List<WorkOrderPlanServiceModel> workOrderPlanServices;
	private List<WorkOrderPlanToolModel> workOrderPlanTools;
	private List<WorkOrderPlanWorkerModel> workOrderPlanWorkers;
	private List<WorkOrderPlanWorkerSwsModel> workOrderPlanWorkerSwss;
}
