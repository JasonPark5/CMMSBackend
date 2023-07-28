package com.psm.boot.wod.service;

import java.util.List;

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

	// 작업요청
    public List<WorkRequestModel> getWorkRequests(WorkRequestCriteria defaultParam) throws Exception {
		return workRequestMapper.getWorkRequests(defaultParam);
    }
    public WorkRequestModel getWorkRequest(WorkRequestCriteria defaultParam) throws Exception {
    	WorkRequestModel model = workRequestMapper.getWorkRequest(defaultParam);
    	model.setDeptList(workRequestMapper.getWorkRequestDepts(defaultParam));
		return model;
    }
	@Transactional
	public void insertWorkRequest(WorkRequestModel model) throws Exception {
		workRequestMapper.insertWorkRequest(model);
		for (WorkRequestDeptModel dom : model.getDeptList()) {
			if (dom.getEditFlag().equals("C")) {
				dom.setWoRequestId(model.getWoRequestId());
				workRequestMapper.insertWorkRequestDept(dom);
			}
		}
	}	
	@Transactional
	public void updateWorkRequest(WorkRequestModel model) throws Exception {
		workRequestMapper.updateWorkRequest(model);
		for (WorkRequestDeptModel dom : model.getDeptList()) {
			if (dom.getEditFlag().equals("C")) {
				dom.setWoRequestId(model.getWoRequestId());
				workRequestMapper.insertWorkRequestDept(dom);
			}
		}
	}	
	@Transactional
	public int deleteWorkRequest(String woRequestId) throws Exception {
		WorkRequestModel model = new WorkRequestModel();
		model.setWoRequestId(woRequestId);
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
