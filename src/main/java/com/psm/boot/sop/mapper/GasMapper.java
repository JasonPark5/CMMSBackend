package com.psm.boot.sop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sop.controller.GasCriteria;
import com.psm.boot.sop.model.GasHasWorkTypeModel;
import com.psm.boot.sop.model.GasModel;

@DefaultConnMapper
public interface GasMapper {
	// 가스항목
	List<GasModel> getGases(GasCriteria defaultParam) throws Exception;
	int insertGas(GasModel gasModel) throws Exception;
	int updateGas(GasModel gasModel) throws Exception;
	// 가스항목별 허가서/작업 종류
	List<GasHasWorkTypeModel> getGasHasWorkTypes(GasCriteria defaultParam) throws Exception;
	int insertGasHasWorkType(GasHasWorkTypeModel gasHasWorkTypeModel) throws Exception;
	int deleteGasHasWorkType(@Param("sopGasId") String sopGasId) throws Exception;
}
