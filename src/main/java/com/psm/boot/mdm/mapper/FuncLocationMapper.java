package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.FuncLocationCriteria;
import com.psm.boot.mdm.model.FuncLocationModel;

@DefaultConnMapper
public interface FuncLocationMapper {
	List<FuncLocationModel> getFuncLocations(FuncLocationCriteria defaultParam) throws Exception;
	FuncLocationModel getFuncLocation(FuncLocationCriteria defaultParam) throws Exception;
	int insertFuncLocation(FuncLocationModel model) throws Exception;
	int updateFuncLocation(FuncLocationModel model) throws Exception;
	int deleteFuncLocation(FuncLocationModel model) throws Exception;
}
