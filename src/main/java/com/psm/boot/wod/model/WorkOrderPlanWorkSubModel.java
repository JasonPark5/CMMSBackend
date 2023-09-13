package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class WorkOrderPlanWorkSubModel extends BaseModel {
	private List<WorkOrderPlanMaterialModel> materialList;
	private List<WorkOrderPlanServiceModel> serviceList;
}
