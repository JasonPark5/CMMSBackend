package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.DeptCriteria;
import com.psm.boot.mdm.model.DeptModel;

@DefaultConnMapper
public interface DeptMapper {
	List<DeptModel> getDepts(DeptCriteria defaultParam) throws Exception;
	DeptModel getDept(DeptCriteria defaultParam) throws Exception;
	int checkDept(DeptCriteria defaultParam) throws Exception;
	int insertDept(DeptModel model) throws Exception;
	int updateDept(DeptModel model) throws Exception;
	int deleteDept(DeptModel model) throws Exception;
}
