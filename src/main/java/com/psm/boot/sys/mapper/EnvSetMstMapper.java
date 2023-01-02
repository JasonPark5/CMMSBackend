package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.EnvSetMstCriteria;
import com.psm.boot.sys.model.EnvSetMstModel;

@DefaultConnMapper
public interface EnvSetMstMapper {
	List<EnvSetMstModel> getEnvSetMsts(EnvSetMstCriteria defaultParam) throws Exception;
	EnvSetMstModel getEnvSetMst(EnvSetMstCriteria defaultParam) throws Exception;
	int insertEnvSetMst(EnvSetMstModel attachsetting) throws Exception;
	int updateEnvSetMst(EnvSetMstModel attachsetting) throws Exception;
	int deleteEnvSetMst(EnvSetMstCriteria defaultParam) throws Exception;
}