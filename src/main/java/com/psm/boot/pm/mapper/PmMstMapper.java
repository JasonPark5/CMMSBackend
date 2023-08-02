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
}
