package com.psm.boot.wod.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.wod.model.WorkRequestEquipModel;
import com.psm.boot.wod.controller.WorkRequestCriteria;
import com.psm.boot.wod.model.WorkRequestDeptModel;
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

	List<WorkRequestDeptModel> getWorkRequestDepts(WorkRequestCriteria defaultParam) throws Exception;
	int insertWorkRequestDept(WorkRequestDeptModel model) throws Exception;
	int deleteWorkRequestDept(WorkRequestDeptModel model) throws Exception;

	List<WorkRequestEquipModel> getWorkRequestEquipment(String woRequestId) throws Exception;
	void insertWorkRequestEquipment(WorkRequestEquipModel model) throws Exception;
	void deleteWorkRequestEquipment(WorkRequestEquipModel model) throws Exception;

}
