package com.psm.boot.mdm.service;

import java.util.Collection;
import java.util.List;

import com.psm.boot.mdm.model.ProcessDeptModel;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.lucene.util.CollectionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.mdm.controller.ProcessCriteria;
import com.psm.boot.mdm.mapper.ProcessMapper;
import com.psm.boot.mdm.model.ProcessModel;

@Service
public class ProcessService {
	@Autowired
	private ProcessMapper processMapper;

    public List<ProcessModel> getProcesses(ProcessCriteria defaultParam) throws Exception {
		return processMapper.getProcesses(defaultParam);
    }
    
    public ProcessModel getProcess(ProcessCriteria defaultParam, String processCd) throws Exception {
    	defaultParam.setProcessCd(processCd);
    	return processMapper.getProcess(defaultParam);
    }
    
    public ProcessModel getProcessByCodes(ProcessCriteria defaultParam, String processCd) throws Exception {
    	defaultParam.setProcessCd(processCd);
    	return processMapper.getProcessByCodes(defaultParam);
    }

    public int checkProcessCd(ProcessCriteria defaultParam, String processCd) throws Exception {
    	defaultParam.setProcessCd(processCd);
        return processMapper.checkProcessCd(defaultParam);
    }
	public void insertProcess(ProcessModel model) throws Exception {
		processMapper.insertProcess(model);
		ProcessCriteria defaultParam = new ProcessCriteria();
		defaultParam.setProcessCd(model.getProcessCd());
		processMapper.deleteProcessDept(defaultParam);
		if (StringUtils.isNotBlank(model.getManagementDepts())) {
			String[] deptArray = model.getManagementDepts().split(",");
			if (ArrayUtils.isNotEmpty(deptArray)) {
				for (String dept : deptArray) {
					ProcessDeptModel processDeptModel = new ProcessDeptModel();
					processDeptModel.setProcessDeptCd(dept);
					processDeptModel.setProcessCd(model.getProcessCd());
					processDeptModel.setRegUserId(model.getRegUserId());
					processMapper.insertProcessDept(processDeptModel);
				}
			}
		}
	}	
	public void updateProcess(ProcessModel model) throws Exception {
		processMapper.updateProcess(model);
		ProcessCriteria defaultParam = new ProcessCriteria();
		defaultParam.setProcessCd(model.getProcessCd());
		processMapper.deleteProcessDept(defaultParam);
		if (StringUtils.isNotBlank(model.getManagementDepts())) {
			String[] deptArray = model.getManagementDepts().split(",");
			if (ArrayUtils.isNotEmpty(deptArray)) {
				for (String dept : deptArray) {
					ProcessDeptModel processDeptModel = new ProcessDeptModel();
					processDeptModel.setProcessDeptCd(dept);
					processDeptModel.setProcessCd(model.getProcessCd());
					processDeptModel.setRegUserId(model.getRegUserId());
					processMapper.insertProcessDept(processDeptModel);
				}
			}
		}
	}	
	public int deleteProcess(String processCd) throws Exception {
		ProcessCriteria model = new ProcessCriteria();
		model.setProcessCd(processCd);
		return processMapper.deleteProcess(model);
	}
	
	public List<ProcessModel> getUpProcesses() throws Exception {
		return processMapper.getUpProcesses();
    }
}
