package com.psm.boot.mdm.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.DeptManagerCriteria;
import com.psm.boot.mdm.model.DeptManagerModel;

import java.util.List;

@DefaultConnMapper
public interface DeptManagerMapper {
	List<DeptManagerModel> getDeptManagers(DeptManagerCriteria defaultParam) throws Exception;
	int insertDeptManager(DeptManagerModel model) throws Exception;
	int updateDeptManager(DeptManagerModel model) throws Exception;
	int deleteDeptManager(DeptManagerModel model) throws Exception;
}
