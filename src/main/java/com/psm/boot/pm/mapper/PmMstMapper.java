package com.psm.boot.pm.mapper;

import java.util.List;

import com.psm.boot.mdm.model.*;
import com.psm.boot.pm.model.*;
import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.pm.controller.PmMstCriteria;

@DefaultConnMapper
public interface PmMstMapper {
	
	List<PmMstModel> getPmMsts(PmMstCriteria defaultParam) throws Exception;
	List<PmMstModel> getPmMstsCalendar(PmMstCriteria defaultParam) throws Exception;
	List<PmMstModel> getPmWorkOrderCalendar(PmMstCriteria defaultParam) throws Exception;
	PmMstModel getPmMst(PmMstCriteria defaultParam) throws Exception;
	int insertPmMst(PmMstModel model) throws Exception;
	int updatePmMst(PmMstModel model) throws Exception;
	int deletePmMst(@Param("pmMstId") String pmMstId) throws Exception;

	// 설비
	List<PmMstEquipModel> getPmMstEquipments(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstEquipment(PmMstEquipModel model) throws Exception;
	int deletePmMstEquipByMain(PmMstEquipModel model) throws Exception;
	int deletePmMstEquipment(PmMstEquipModel model) throws Exception;
	
	// 코스트센터
	List<PmMstCostModel> getPmMstCosts(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstCost(PmMstCostModel model) throws Exception;
	int updatePmMstCost(PmMstCostModel model) throws Exception;
	int deletePmMstCost(PmMstCostModel model) throws Exception;

	// 작업계획
	List<PmMstWorkModel> getPmMstWorks(PmMstCriteria defaultParam) throws Exception;
	PmMstWorkModel getPmMstWork(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstWork(PmMstWorkModel model) throws Exception;
	int updatePmMstWork(PmMstWorkModel model) throws Exception;
	int deletePmMstWork(@Param("pmMstWorkId") String pmMstWorkId) throws Exception;


	// 자재
	List<PmMstMaterialModel> getPmMstMaterials(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstMaterial(PmMstMaterialModel model) throws Exception;
	int updatePmMstMaterial(PmMstMaterialModel model) throws Exception;
	int deletePmMstMaterial(PmMstMaterialModel model) throws Exception;
	
	// 서비스
	List<PmMstServiceModel> getPmMstServices(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstService(PmMstServiceModel model) throws Exception;
	int updatePmMstService(PmMstServiceModel model) throws Exception;
	int deletePmMstService(PmMstServiceModel model) throws Exception;
	
	// 공기구
	List<PmMstToolModel> getPmMstTools(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstTool(PmMstToolModel model) throws Exception;
	int updatePmMstTool(PmMstToolModel model) throws Exception;
	int deletePmMstTool(PmMstToolModel model) throws Exception;
	
	// 작업자
	List<PmMstWorkerModel> getPmMstWorkers(PmMstCriteria defaultParam) throws Exception;
	int insertPmMstWorker(PmMstWorkerModel model) throws Exception;
	int updatePmMstWorker(PmMstWorkerModel model) throws Exception;
	int deletePmMstWorker(PmMstWorkerModel model) throws Exception;
	
	List<PmRecommCheckModel> recommPmCheck(PmMstCriteria defaultParam) throws Exception;
	List<PmRecommDailyModel> recommPmDaily(PmMstCriteria defaultParam) throws Exception;
}
