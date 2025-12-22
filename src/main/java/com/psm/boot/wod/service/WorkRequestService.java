package com.psm.boot.wod.service;

import java.util.List;

import com.psm.boot.sys.controller.ApprovalCriteria;
import com.psm.boot.sys.mapper.ApprovalMapper;
import com.psm.boot.sys.model.ApprovalExistModel;
import com.psm.boot.wod.model.WorkRequestEquipModel;
import org.apache.commons.collections4.CollectionUtils;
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
    	model.setEquipList(workRequestMapper.getWorkRequestEquips(defaultParam));
		return model;
    }
	@Transactional
	public void insertWorkRequest(WorkRequestModel model) throws Exception {
		workRequestMapper.insertWorkRequest(model);
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (WorkRequestEquipModel dom : model.getEquipList()) {
				if ("C".equals(dom.getEditFlag())) {
					dom.setWoRequestId(model.getWoRequestId());
					workRequestMapper.insertWorkRequestEquip(dom);
				} else if ("U".equals(dom.getEditFlag())) {
					workRequestMapper.updateWorkRequestEquip(dom);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteEquipList())) {
			for (WorkRequestEquipModel dom : model.getDeleteEquipList()) {
				workRequestMapper.deleteWorkRequestEquip(dom);
			}
		}
	}	
	@Transactional
	public void updateWorkRequest(WorkRequestModel model) throws Exception {
		workRequestMapper.updateWorkRequest(model);
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (WorkRequestEquipModel dom : model.getEquipList()) {
				if ("C".equals(dom.getEditFlag())) {
					dom.setWoRequestId(model.getWoRequestId());
					workRequestMapper.insertWorkRequestEquip(dom);
				} else if ("U".equals(dom.getEditFlag())) {
					workRequestMapper.updateWorkRequestEquip(dom);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteEquipList())) {
			for (WorkRequestEquipModel dom : model.getDeleteEquipList()) {
				workRequestMapper.deleteWorkRequestEquip(dom);
			}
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
}
