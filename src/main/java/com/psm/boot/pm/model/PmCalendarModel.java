package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.wod.model.WorkOrderPlanModel;
import lombok.Data;

import java.util.List;

@Data
public class PmCalendarModel extends BaseModel {
	private List<PmMstModel> calendarList;
	private List<PmMstModel> workOrderList;
}
