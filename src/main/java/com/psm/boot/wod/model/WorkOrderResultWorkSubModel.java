package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class WorkOrderResultWorkSubModel extends BaseModel {
	private List<WorkOrderResultMaterialModel> materialList;
	private List<WorkOrderResultServiceModel> serviceList;
}
