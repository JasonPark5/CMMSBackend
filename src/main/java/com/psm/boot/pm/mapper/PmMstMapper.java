package com.psm.boot.pm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.model.PmMstAllModel;
import com.psm.boot.pm.model.PmMstEquipModel;
import com.psm.boot.pm.model.PmMstMaterialModel;
import com.psm.boot.pm.model.PmMstModel;
import com.psm.boot.pm.model.PmMstRecomModel;
import com.psm.boot.pm.model.PmMstServiceModel;
import com.psm.boot.pm.model.PmMstStepModel;
import com.psm.boot.pm.model.PmMstToolModel;
import com.psm.boot.pm.model.PmMstWorkerModel;

@DefaultConnMapper
public interface PmMstMapper {
	
	List<PmMstModel> getPmMsts(PmMstCriteria defaultParam) throws Exception;
	PmMstAllModel getPmMst(PmMstCriteria defaultParam) throws Exception;
	int insertPmMst(PmMstAllModel model) throws Exception;
	int updatePmMst(PmMstAllModel model) throws Exception;
	int deletePmMst(@Param("pmMstId") String pmMstId) throws Exception;
	
	List<PmMstEquipModel> getPmMstEquips(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstEquip(PmMstEquipModel model) throws Exception;
	int deletePmMstEquip(PmMstEquipModel model) throws Exception;

	List<PmMstRecomModel> getPmMstRecommends(PmMstCriteria defaultParam) throws Exception;

	List<PmMstStepModel> getPmSteps(PmMstCriteria defaultParam) throws Exception;
	int insertPmStep(PmMstStepModel model) throws Exception;
	int updatePmStep(PmMstStepModel model) throws Exception;
	int deletePmStep(PmMstStepModel model) throws Exception;

	List<PmMstMaterialModel> getPmMaterials(PmMstCriteria defaultParam) throws Exception;
	int insertPmMaterial(PmMstMaterialModel model) throws Exception;
	int updatePmMaterial(PmMstMaterialModel model) throws Exception;
	int deletePmMaterial(PmMstMaterialModel model) throws Exception;

	List<PmMstServiceModel> getPmServices(PmMstCriteria defaultParam) throws Exception;
	int insertPmService(PmMstServiceModel model) throws Exception;
	int updatePmService(PmMstServiceModel model) throws Exception;
	int deletePmService(PmMstServiceModel model) throws Exception;

	List<PmMstWorkerModel> getPmWorkers(PmMstCriteria defaultParam) throws Exception;
	int insertPmWorker(PmMstWorkerModel model) throws Exception;
	int updatePmWorker(PmMstWorkerModel model) throws Exception;
	int deletePmWorker(PmMstWorkerModel model) throws Exception;

	List<PmMstToolModel> getPmTools(PmMstCriteria defaultParam) throws Exception;
	int insertPmTool(PmMstToolModel model) throws Exception;
	int updatePmTool(PmMstToolModel model) throws Exception;
	int deletePmTool(PmMstToolModel model) throws Exception;
}
