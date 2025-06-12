package com.psm.boot.mdm.mapper;

import java.util.List;
import java.util.Map;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.ProcessCriteria;
import com.psm.boot.mdm.model.ProcessDeptModel;
import com.psm.boot.mdm.model.ProcessModel;
import com.psm.boot.sys.model.CodeMstModel;

@DefaultConnMapper
public interface ProcessMapper {
	List<ProcessModel> getProcesses(ProcessCriteria defaultParam) throws Exception;
	ProcessModel getProcess(ProcessCriteria defaultParam) throws Exception;
	ProcessModel getProcessByCodes(ProcessCriteria defaultParam) throws Exception;
	List<CodeMstModel> getProcessByCodeNames(Map<String, Object> defaultParam) throws Exception;
	int checkProcessCd(ProcessCriteria defaultParam) throws Exception;
	int insertProcess(ProcessModel model) throws Exception;
	int updateProcess(ProcessModel model) throws Exception;
	int deleteProcess(ProcessCriteria defaultParam) throws Exception;
	int insertProcessDept(ProcessDeptModel model) throws Exception;
	int updateProcessDept(ProcessDeptModel model) throws Exception;
	int deleteProcessDept(ProcessCriteria defaultParam) throws Exception;
	List<ProcessModel> getUpProcesses() throws Exception;
}
