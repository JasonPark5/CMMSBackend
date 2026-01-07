package com.psm.boot.wod.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.controller.WorkRequestCriteria;
import com.psm.boot.wod.model.WorkOrderPlanEquipModel;
import com.psm.boot.wod.model.WorkRequestDeptModel;
import com.psm.boot.wod.model.WorkRequestEquipModel;
import com.psm.boot.wod.model.WorkRequestModel;

@DefaultConnMapper
public interface WorkRequestMapper {
	List<WorkRequestModel> getWorkRequests(WorkRequestCriteria defaultParam) throws Exception;
	WorkRequestModel getWorkRequest(WorkRequestCriteria defaultParam) throws Exception;
	int insertWorkRequest(WorkRequestModel model) throws Exception;
	int updateWorkRequest(WorkRequestModel model) throws Exception;
	int updateWorkRequestStep(WorkRequestModel model) throws Exception;
	int updateWorkRequestRetrieveStep(WorkRequestModel model) throws Exception;
	int deleteWorkRequest(WorkRequestModel model) throws Exception;

	List<WorkRequestEquipModel> getWorkRequestEquips(WorkRequestCriteria defaultParam) throws Exception;
	int insertWorkRequestEquip(WorkRequestEquipModel model) throws Exception;
	int updateWorkRequestEquip(WorkRequestEquipModel model) throws Exception;
	int deleteWorkRequestEquip(WorkRequestEquipModel model) throws Exception;
	int deleteWorkRequestEquipByMain(WorkRequestEquipModel model) throws Exception;

}
