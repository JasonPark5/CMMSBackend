package com.psm.boot.wod.model;

import java.text.SimpleDateFormat;
import java.util.Date;

import lombok.Data;

@Data
public class WorkOrderPlanCopyModel {
	private String plantCd;
	private String workPlanId;
	private String originalWorkPlanId;
    private String regDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
	private String regUserId;
	private String woWorkPlanStepCd;
	private String workOrderNo;
}
