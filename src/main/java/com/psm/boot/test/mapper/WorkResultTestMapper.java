package com.psm.boot.test.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.test.controller.WorkOrderTestCriteria;
import com.psm.boot.wod.model.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface WorkResultTestMapper {

	List<WorkOrderResultWorkModel> getWorkOrderResultWorkByPlan(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultMaterialModel> getWorkOrderResultMaterialByPlan(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultServiceModel> getWorkOrderResultServiceByPlan(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultToolModel> getWorkOrderResultToolByPlan(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultSpareModel> getWorkOrderResultSpareByPlan(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultWorkerByPlan(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerDailyModel> getWorkOrderResultWorkerDailyByPlan(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultCostModel> getWorkOrderResultCostByPlan(WorkOrderTestCriteria defaultParam) throws Exception;

	List<WorkOrderResultWorkModel> getWorkOrderResultWorks(WorkOrderTestCriteria defaultParam) throws Exception;
	WorkOrderResultWorkModel getWorkOrderResultWork(WorkOrderTestCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;
	int updateWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;
	int deleteWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception;

	List<WorkOrderResultMaterialModel> getWorkOrderResultMaterials(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultMaterialModel> getWorkOrderResultAllMaterials(WorkOrderTestCriteria defaultParam) throws Exception;
	int insertWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;
	int updateWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;
	int deleteWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;

	List<WorkOrderResultServiceModel> getWorkOrderResultServices(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultServiceModel> getWorkOrderResultAllServices(WorkOrderTestCriteria defaultParam) throws Exception;
	int insertWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;
	int updateWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;
	int deleteWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;

	WorkOrderResultBreakdownModel getPrevBreakdownDate(WorkOrderTestCriteria defaultParam) throws Exception;
	WorkOrderResultBreakdownModel getWorkOrderResultBreakdown(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultBreakdownCodeModel> getWorkOrderResultBreakdownCodes(@Param("workResultBreakdownId") String workResultBreakdownId, @Param("breakdownResultTypeCd") String breakdownResultTypeCd) throws Exception;
	int insertWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception;
	int updateWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception;
	int deleteWorkOrderResultBreakdownCode(WorkOrderResultBreakdownModel model) throws Exception;
	int insertWorkOrderResultBreakdownCode(WorkOrderResultBreakdownCodeModel model) throws Exception;

	WorkOrderResultWorkDailyModel getWorkOrderResultWorkDaily(WorkOrderTestCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception;
	int updateWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception;
	List<WorkOrderResultInnerWorkerDailyModel> getWorkOrderResultInnerWorkersDaily(WorkOrderTestCriteria defaultParam) throws Exception;
	int saveWorkOrderResultInnerWorkDaily(WorkOrderResultInnerWorkerDailyModel model) throws Exception;
	int deleteWorkOrderResultInnerWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception;

	List<WorkOrderResultToolModel> getWorkOrderResultTools(WorkOrderTestCriteria defaultParam) throws Exception;
	int insertWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;
	int updateWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;
	int deleteWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;

	List<WorkOrderResultSpareModel> getWorkOrderResultSpares(WorkOrderTestCriteria defaultParam) throws Exception;
	int insertWorkOrderResultSpare(WorkOrderResultSpareModel model) throws Exception;
	int updateWorkOrderResultSpare(WorkOrderResultSpareModel model) throws Exception;
	int deleteWorkOrderResultSpare(WorkOrderResultSpareModel model) throws Exception;

	List<WorkOrderResultWorkerModel> getWorkOrderResultWorkers(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers2(WorkOrderTestCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultWorkerAndDaily(WorkOrderTestCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;
	int updateWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;
	int deleteWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;

	List<WorkOrderResultWorkerDailyModel> getWorkOrderResultDailies(WorkOrderTestCriteria defaultParam) throws Exception;
	int insertWorkOrderResultDaily(WorkOrderResultWorkerDailyModel model) throws Exception;
	int updateWorkOrderResultDaily(WorkOrderResultWorkerDailyModel model) throws Exception;
	int deleteWorkOrderResultDailies(@Param("workResultWorkerId") String workResultWorkerId) throws Exception;
	int deleteWorkOrderResultDaily(WorkOrderResultWorkerDailyModel model) throws Exception;

	List<WorkOrderResultMaintanenceCostModel> getWorkOrderResultMaintanenceCosts(WorkOrderTestCriteria defaultParam) throws Exception;

}
