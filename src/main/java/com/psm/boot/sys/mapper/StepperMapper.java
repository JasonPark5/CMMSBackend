package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.StepperCriteria;
import com.psm.boot.sys.model.StepperGrpModel;
import com.psm.boot.sys.model.StepperMstModel;

@DefaultConnMapper
public interface StepperMapper {
	List<StepperGrpModel> getStepperGrps(StepperCriteria defaultParam) throws Exception;
	StepperGrpModel getStepperGrp(StepperCriteria defaultParam) throws Exception;
	int insertStepperGrp(StepperGrpModel codedtl) throws Exception;
	int updateStepperGrp(StepperGrpModel codedtl) throws Exception;
	int deleteStepperGrp(StepperGrpModel codedtl) throws Exception;

	List<StepperMstModel> getStepperMsts(StepperCriteria defaultParam) throws Exception;
	StepperMstModel getStepperMst(StepperCriteria defaultParam) throws Exception;
	int insertStepperMst(StepperMstModel codedtl) throws Exception;
	int updateStepperMst(StepperMstModel codedtl) throws Exception;
	int deleteStepperMst(StepperMstModel codedtl) throws Exception;
}