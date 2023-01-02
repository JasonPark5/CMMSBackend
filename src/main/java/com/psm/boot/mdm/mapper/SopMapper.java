package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.SopCriteria;
import com.psm.boot.mdm.model.SopChemModel;
import com.psm.boot.mdm.model.SopListModel;
import com.psm.boot.mdm.model.SopMmModel;
import com.psm.boot.mdm.model.SopModel;
import com.psm.boot.mdm.model.SopStepHazardFactorModel;
import com.psm.boot.mdm.model.SopStepModel;

@DefaultConnMapper
public interface SopMapper {
	List<SopListModel> getSopStepList(SopCriteria defaultParam) throws Exception;
	List<SopListModel> getSoplisthazard(SopCriteria defaultParam) throws Exception;
	List<SopListModel> getSoplisthazardreason(SopCriteria defaultParam) throws Exception;
	List<SopListModel> getSoplistProcesshazards(SopCriteria defaultParam) throws Exception;
	List<SopListModel> getSoplistProcesshazardreasons(SopCriteria defaultParam) throws Exception;
	List<SopListModel> getProcessSophazard(SopCriteria defaultParam) throws Exception;
	
	List<SopModel> getSops(SopCriteria defaultParam) throws Exception;
	List<SopModel> getSopRevs(SopCriteria defaultParam) throws Exception;
	SopModel getSop(SopCriteria defaultParam) throws Exception;
	int checkSop(SopCriteria defaultParam) throws Exception;
	int insertSop(SopModel model) throws Exception;
	int updateSop(SopModel model) throws Exception;
	int deleteSop(SopModel model) throws Exception;

	List<SopStepModel> getSopSteps(SopCriteria defaultParam) throws Exception;
	SopStepModel getSopStep(SopCriteria defaultParam) throws Exception;
	int insertSopStep(SopStepModel model) throws Exception;
	int updateSopStep(SopStepModel model) throws Exception;
	int deleteSopStep(SopStepModel model) throws Exception;

	List<SopMmModel> getSopMms(SopCriteria defaultParam) throws Exception;
	int insertSopMm(SopMmModel model) throws Exception;
	int deleteSopMm(SopMmModel model) throws Exception;
	List<SopChemModel> getSopChems(SopCriteria defaultParam) throws Exception;
	int insertSopChem(SopChemModel model) throws Exception;
	int deleteSopChem(SopChemModel model) throws Exception;

	List<SopStepHazardFactorModel> getSopStepHazardFactors(SopCriteria defaultParam) throws Exception;
	int insertSopStepHazardFactor(SopStepHazardFactorModel model) throws Exception;
	int updateSopStepHazardFactor(SopStepHazardFactorModel model) throws Exception;
	int deleteSopStepHazardFactor(SopStepHazardFactorModel model) throws Exception;
}
