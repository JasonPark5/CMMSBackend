package com.psm.boot.wod.service;

import java.util.List;

import com.psm.boot.sys.mapper.ApprovalMapper;
import com.psm.boot.sys.model.ApprovalExistModel;
import com.psm.boot.wod.model.WorkRequestEquipModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.wod.controller.WorkRequestCriteria;
import com.psm.boot.wod.mapper.WorkRequestMapper;
import com.psm.boot.wod.model.WorkRequestDeptModel;
import com.psm.boot.wod.model.WorkRequestModel;

@Service
public class WorkRequestService {
	@Autowired
	private WorkRequestMapper workRequestMapper;
	@Autowired
	private ApprovalMapper approvalMapper;

	// 작업요청
    public List<WorkRequestModel> getWorkRequests(WorkRequestCriteria defaultParam) throws Exception {
		return workRequestMapper.getWorkRequests(defaultParam);
    }
    public WorkRequestModel getWorkRequest(WorkRequestCriteria defaultParam) throws Exception {
    	WorkRequestModel model = workRequestMapper.getWorkRequest(defaultParam);
    	model.setDeptList(workRequestMapper.getWorkRequestDepts(defaultParam));
		model.setEquipList(workRequestMapper.getWorkRequestEquipment(defaultParam.getWoRequestId()));
		return model;
    }
	@Transactional
	public void insertWorkRequest(WorkRequestModel model) throws Exception {
		workRequestMapper.insertWorkRequest(model);
		for (WorkRequestEquipModel dom : model.getEquipList()) {
			if ("C".equals(dom.getEditFlag())) {
				dom.setWoRequestId(model.getWoRequestId());
				workRequestMapper.insertWorkRequestEquipment(dom);
			}
		}
	}	
	@Transactional
	public void updateWorkRequest(WorkRequestModel model) throws Exception {
		workRequestMapper.updateWorkRequest(model);
		for (WorkRequestEquipModel equip : model.getEquipList()) {
			equip.setWoRequestId(model.getWoRequestId());
			if ("C".equals(equip.getEditFlag())) {
				workRequestMapper.insertWorkRequestEquipment(equip);
			} else if ("U".equals(equip.getEditFlag())) {
				workRequestMapper.insertWorkRequestEquipment(equip);
			}
		}
		for (WorkRequestEquipModel delEquip : model.getDeleteEquipList()) {
			delEquip.setWoRequestId(model.getWoRequestId());
			workRequestMapper.deleteWorkRequestEquipment(delEquip);
		}
	}
	@Transactional
	public int deleteWorkRequest(String woRequestId) throws Exception {
		WorkRequestModel model = new WorkRequestModel();
		model.setWoRequestId(woRequestId);

		ApprovalExistModel existModel = approvalMapper.getApprovalExist("APTC000004", woRequestId);
		if (existModel != null) {
			approvalMapper.deleteApprovalRequest(existModel.getSysApprovalRequestId());
			approvalMapper.deleteApprovalConnect(existModel.getSysApprovalRequestId());
			approvalMapper.deleteApprovalLine(existModel.getSysApprovalRequestId());
		}
		return workRequestMapper.deleteWorkRequest(model);
	}

	// 작업부서
    public List<WorkRequestDeptModel> getWorkRequestDepts(WorkRequestCriteria defaultParam) throws Exception {
		return workRequestMapper.getWorkRequestDepts(defaultParam);
    }
	@Transactional
	public int insertWorkRequestDept(List<WorkRequestDeptModel> model) throws Exception {
		int result = 0;
		for (WorkRequestDeptModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workRequestMapper.insertWorkRequestDept(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkRequestDept(List<WorkRequestDeptModel> model) throws Exception {
		int result = 0;
		for (WorkRequestDeptModel dom : model) {
			result += workRequestMapper.deleteWorkRequestDept(dom);
		}
		return result;
	}
}
