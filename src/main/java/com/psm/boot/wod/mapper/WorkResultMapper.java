package com.psm.boot.wod.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.model.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface WorkResultMapper {

	List<WorkOrderResultWorkModel> getWorkOrderResultWorkByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultMaterialModel> getWorkOrderResultMaterialByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultServiceModel> getWorkOrderResultServiceByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultToolModel> getWorkOrderResultToolByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultSpareModel> getWorkOrderResultSpareByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultWorkerByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerDailyModel> getWorkOrderResultWorkerDailyByPlan(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultCostModel> getWorkOrderResultCostByPlan(WorkOrderCriteria defaultParam) throws Exception;

	List<WorkOrderResultWorkModel> getWorkOrderResultWorks(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderResultWorkModel getWorkOrderResultWork(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;
	int updateWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;
	int deleteWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;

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

	List<WorkOrderResultToolModel> getWorkOrderResultTools(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;
	int updateWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;
	int deleteWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;

	List<WorkOrderResultSpareModel> getWorkOrderResultSpares(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultSpare(WorkOrderResultSpareModel model) throws Exception;
	int updateWorkOrderResultSpare(WorkOrderResultSpareModel model) throws Exception;
	int deleteWorkOrderResultSpare(WorkOrderResultSpareModel model) throws Exception;

	List<WorkOrderResultWorkerModel> getWorkOrderResultWorkers(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers2(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultWorkerAndDaily(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;
	int updateWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;
	int deleteWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;

	List<WorkOrderResultWorkerDailyModel> getWorkOrderResultDailies(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultDaily(WorkOrderResultWorkerDailyModel model) throws Exception;
	int updateWorkOrderResultDaily(WorkOrderResultWorkerDailyModel model) throws Exception;
	int deleteWorkOrderResultDailies(@Param("workResultWorkerId") String workResultWorkerId) throws Exception;
	int deleteWorkOrderResultDaily(WorkOrderResultWorkerDailyModel model) throws Exception;

	List<WorkOrderResultMaintanenceCostModel> getWorkOrderResultMaintanenceCosts(WorkOrderCriteria defaultParam) throws Exception;

}
