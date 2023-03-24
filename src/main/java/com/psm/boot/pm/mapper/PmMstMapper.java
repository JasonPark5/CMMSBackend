package com.psm.boot.pm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.model.PmMstEquipModel;
import com.psm.boot.pm.model.PmMstModel;
import com.psm.boot.pm.model.PmMstRecomModel;

@DefaultConnMapper
public interface PmMstMapper {
	
	List<PmMstModel> getPmMsts(PmMstCriteria defaultParam) throws Exception;
	PmMstModel getPmMst(PmMstCriteria defaultParam) throws Exception;
	int insertPmMst(PmMstModel model) throws Exception;
	int updatePmMst(PmMstModel model) throws Exception;
	int deletePmMst(@Param("pmMstId") String pmMstId) throws Exception;
	
	List<PmMstEquipModel> getPmMstEquips(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstEquip(PmMstEquipModel model) throws Exception;
	int deletePmMstEquip(PmMstEquipModel model) throws Exception;

	List<PmMstRecomModel> getPmMstRecommends(PmMstCriteria defaultParam) throws Exception;
}
