package com.psm.boot.wod.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.model.WorkOrderResultBreakdownCodeModel;
import com.psm.boot.wod.model.WorkOrderResultBreakdownModel;
import com.psm.boot.wod.model.WorkOrderResultCostModel;
import com.psm.boot.wod.model.WorkOrderResultEquipModel;
import com.psm.boot.wod.model.WorkOrderResultInnerWorkerDailyModel;
import com.psm.boot.wod.model.WorkOrderResultInnerWorkerModel;
import com.psm.boot.wod.model.WorkOrderResultInoutModel;
import com.psm.boot.wod.model.WorkOrderResultMaintanenceCostModel;
import com.psm.boot.wod.model.WorkOrderResultMaterialModel;
import com.psm.boot.wod.model.WorkOrderResultModel;
import com.psm.boot.wod.model.WorkOrderResultServiceModel;
import com.psm.boot.wod.model.WorkOrderResultWorkDailyModel;
import com.psm.boot.wod.model.WorkOrderResultWorkModel;

@DefaultConnMapper
public interface WorkOrderResultMapper {
	// 작업계획 -> 작업결과
	WorkOrderResultModel getWorkOrderResultByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultEquipModel> getWorkOrderResultEquipByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkModel> getWorkOrderResultWorkByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultInnerWorkerModel> getWorkOrderResultInnerWorkerByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultMaterialModel> getWorkOrderResultMaterialByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultServiceModel> getWorkOrderResultServiceByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultCostModel> getWorkOrderResultCostByPlan(WorkOrderCriteria defaultParam) throws Exception;
	
	// 작업결과
	WorkOrderResultModel getWorkOrderResult(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResult(WorkOrderResultModel model) throws Exception;
	int updateWorkOrderResult(WorkOrderResultModel model) throws Exception;
	int updateWorkOrderResultByStep(WorkOrderResultModel model) throws Exception;
	int updateWorkOrderResultByStepAppr(WorkOrderResultModel model) throws Exception;
	int deleteWorkOrderResult(WorkOrderResultModel model) throws Exception;
	int deleteWorkOrderResultAll(WorkOrderResultModel model) throws Exception;

	List<WorkOrderResultEquipModel> getWorkOrderResultEquips(WorkOrderCriteria defaultParam) throws Exception;
	int deleteWorkOrderResultEquipByMain(WorkOrderResultEquipModel model) throws Exception;
	int insertWorkOrderResultEquip(WorkOrderResultEquipModel model) throws Exception;
	int deleteWorkOrderResultEquip(WorkOrderResultEquipModel model) throws Exception;

	List<WorkOrderResultWorkModel> getWorkOrderResultWorks(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderResultWorkModel getWorkOrderResultWork(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;
	int updateWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;
	int deleteWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;
	List<WorkOrderResultInnerWorkerModel> getWorkOrderResultInnerWorkers(WorkOrderCriteria defaultParam) throws Exception;
	int saveWorkOrderResultInnerWork(WorkOrderResultInnerWorkerModel model) throws Exception;
	int deleteWorkOrderResultInnerWork(WorkOrderResultWorkModel model) throws Exception;

	List<WorkOrderResultMaterialModel> getWorkOrderResultMaterials(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultMaterialModel> getWorkOrderResultAllMaterials(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;
	int updateWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;
	int deleteWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;

	List<WorkOrderResultServiceModel> getWorkOrderResultServices(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultServiceModel> getWorkOrderResultAllServices(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;
	int updateWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;
	int deleteWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;

	WorkOrderResultBreakdownModel getPrevBreakdownDate(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderResultBreakdownModel getWorkOrderResultBreakdown(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultBreakdownCodeModel> getWorkOrderResultBreakdownCodes(@Param("workResultBreakdownId") String workResultBreakdownId, @Param("breakdownResultTypeCd") String breakdownResultTypeCd) throws Exception;
	int insertWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception;
	int updateWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception;
	int deleteWorkOrderResultBreakdownCode(WorkOrderResultBreakdownModel model) throws Exception;
	int insertWorkOrderResultBreakdownCode(WorkOrderResultBreakdownCodeModel model) throws Exception;

	WorkOrderResultWorkDailyModel getWorkOrderResultWorkDaily(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception;
	int updateWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception;
	List<WorkOrderResultInnerWorkerDailyModel> getWorkOrderResultInnerWorkersDaily(WorkOrderCriteria defaultParam) throws Exception;
	int saveWorkOrderResultInnerWorkDaily(WorkOrderResultInnerWorkerDailyModel model) throws Exception;
	int deleteWorkOrderResultInnerWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception;

	List<WorkOrderResultCostModel> getWorkOrderResultCosts(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultCost(WorkOrderResultCostModel model) throws Exception;
	int updateWorkOrderResultCost(WorkOrderResultCostModel model) throws Exception;
	int deleteWorkOrderResultCost(WorkOrderResultCostModel model) throws Exception;

	List<WorkOrderResultMaintanenceCostModel> getWorkOrderResultMaintanenceCosts(WorkOrderCriteria defaultParam) throws Exception;
	
}
