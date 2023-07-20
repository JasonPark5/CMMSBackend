package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.CostCenterCriteria;
import com.psm.boot.mdm.model.CostCenterModel;

@DefaultConnMapper
public interface CostCenterMapper {
	List<CostCenterModel> getCostCenters(CostCenterCriteria defaultParam) throws Exception;
	CostCenterModel getCostCenter(CostCenterCriteria defaultParam) throws Exception;
	int getCostCenterExist(CostCenterModel model) throws Exception;
	int insertCostCenter(CostCenterModel model) throws Exception;
	int updateCostCenter(CostCenterModel model) throws Exception;
	int deleteCostCenter(CostCenterModel model) throws Exception;
}
