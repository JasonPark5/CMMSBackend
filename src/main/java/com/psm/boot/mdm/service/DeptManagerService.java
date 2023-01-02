package com.psm.boot.mdm.service;

import com.psm.boot.mdm.controller.DeptManagerCriteria;
import com.psm.boot.mdm.mapper.DeptManagerMapper;
import com.psm.boot.mdm.model.DeptManagerModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptManagerService {
	@Autowired
	private DeptManagerMapper deptManagerMapper;
	
    public List<DeptManagerModel> getDeptManagers(DeptManagerCriteria defaultParam) throws Exception {
		return deptManagerMapper.getDeptManagers(defaultParam);
    }
	public int saveDeptManager(List<DeptManagerModel> model) throws Exception {
		int result = 0;
		for (DeptManagerModel grp : model) {
			if (grp.getEditFlag().equals("C")) {
				result += deptManagerMapper.insertDeptManager(grp);
			} else if (grp.getEditFlag().equals("U")) {
				result += deptManagerMapper.updateDeptManager(grp);
			}
		}
		return result;
	}	
	public int deleteDeptManager(List<DeptManagerModel> model) throws Exception {
		int result = 0;
		for (DeptManagerModel dom : model) {
			result += deptManagerMapper.deleteDeptManager(dom);
		}
		return result;
	}
}
