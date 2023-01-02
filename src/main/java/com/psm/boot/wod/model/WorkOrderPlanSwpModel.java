package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderPlanSwpModel extends BaseModel {
	private String workPlanId;
	private String sopWorkPermitId;
}
