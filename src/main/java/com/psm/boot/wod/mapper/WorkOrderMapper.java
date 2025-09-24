package com.psm.boot.wod.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.model.*;
import org.apache.ibatis.annotations.Param;

@DefaultConnMapper
public interface WorkOrderMapper {
	// 일일작업계획 목록
	List<WorkOrderDailyPlanModel> getWorkOrderDailyPlans(WorkOrderCriteria defaultParam) throws Exception;
	// 작업요청 완료시 작업지시서 초기데이터
	List<WorkOrderPlanModel> getWorkOrderPlanByRequest(WorkOrderCriteria defaultParam) throws Exception;
	// 작업계획 작성 시작 (작업요청서 있는 경우)
	int updateWorkOrderPlanStart(WorkOrderPlanModel model) throws Exception;
	// 작업취소
	int updateWorkOrderPlanCancel(WorkOrderPlanModel model) throws Exception;
	
	// 작업계획
	List<WorkOrderPlanModel> getWorkOrderPlans(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderPlanCalendarModel> getWorkOrderPlansCalendar(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderPlanModel getWorkOrderPlan(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderPlanModel getWorkResultPlan(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderPlanModel getWorkOrderFindPlan(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderPlanModel getWorkOrderPlanInstruct(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlan(WorkOrderPlanModel model) throws Exception;
	int updateWorkOrderPlan(WorkOrderPlanModel model) throws Exception;
	int updateWorkOrderPlanEquip(WorkOrderPlanModel model) throws Exception;
	int updateWorkOrderPlanInstruct(WorkOrderPlanModel model) throws Exception;
	int updateWorkOrderPlanByStep(WorkOrderPlanModel model) throws Exception;
	int updateWorkOrderPlanByStepAppr(WorkOrderPlanModel model) throws Exception;
	int deleteWorkOrderPlan(WorkOrderPlanModel model) throws Exception;
	int deleteWorkOrderPlanAll(WorkOrderPlanModel model) throws Exception;

	List<WorkOrderPlanEquipModel> getWorkOrderPlanEquips(WorkOrderCriteria defaultParam) throws Exception;
	int deleteWorkOrderPlanEquipByMain(WorkOrderPlanEquipModel model) throws Exception;
	int insertWorkOrderPlanEquip(WorkOrderPlanEquipModel model) throws Exception;
	int deleteWorkOrderPlanEquip(WorkOrderPlanEquipModel model) throws Exception;

	List<WorkOrderPlanWorkModel> getWorkOrderPlanWorks(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderPlanWorkModel getWorkOrderPlanWork(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderPlanWorkModel getWorkOrderPlanWorkPrint(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanWork(WorkOrderPlanWorkModel model) throws Exception;
	int updateWorkOrderPlanWork(WorkOrderPlanWorkModel model) throws Exception;
	int updateWorkOrderPlanWorkInstruct(WorkOrderPlanWorkModel model) throws Exception;
	int deleteWorkOrderPlanWork(WorkOrderPlanWorkModel model) throws Exception;
	List<WorkOrderPlanInnerWorkerModel> getWorkOrderPlanInnerWorkers(WorkOrderCriteria defaultParam) throws Exception;
	int saveWorkOrderPlanInnerWork(WorkOrderPlanInnerWorkerModel model) throws Exception;
	int deleteWorkOrderPlanInnerWork(WorkOrderPlanWorkModel model) throws Exception;

	List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterials(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterialsPrint(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderPlanMaterialModel> getWorkOrderPlanAllMaterials(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;
	int updateWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;
	int deleteWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;

	List<WorkOrderPlanServiceModel> getWorkOrderPlanServices(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderPlanServiceModel> getWorkOrderPlanServicesPrint(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderPlanServiceModel> getWorkOrderPlanAllServices(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;
	int updateWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;
	int deleteWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;

	List<WorkOrderPlanCostModel> getWorkOrderPlanCosts(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanCost(WorkOrderPlanCostModel model) throws Exception;
	int updateWorkOrderPlanCost(WorkOrderPlanCostModel model) throws Exception;
	int deleteWorkOrderPlanCost(WorkOrderPlanCostModel model) throws Exception;

	List<WorkOrderPlanToolModel> getWorkOrderPlanTools(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;
	int updateWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;
	int deleteWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;

	List<WorkOrderPlanSpareModel> getWorkOrderPlanSpares(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanSpare(WorkOrderPlanSpareModel model) throws Exception;
	int updateWorkOrderPlanSpare(WorkOrderPlanSpareModel model) throws Exception;
	int deleteWorkOrderPlanSpare(WorkOrderPlanSpareModel model) throws Exception;

	List<WorkOrderPlanWorkerModel> getWorkOrderPlanWorkers(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderPlanWorkerModel> getWorkOrderPlanAllWorkers(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;
	int updateWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;
	int deleteWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;

	List<WorkOrderPlanWorkerDailyModel> getWorkOrderPlanDailies(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanDaily(WorkOrderPlanWorkerDailyModel model) throws Exception;
	int updateWorkOrderPlanDaily(WorkOrderPlanWorkerDailyModel model) throws Exception;
	int deleteWorkOrderPlanDailies(@Param("workPlanWorkerId") String workPlanWorkerId) throws Exception;
	int deleteWorkOrderPlanDaily(WorkOrderPlanWorkerDailyModel model) throws Exception;


	WorkOrderResultBreakdownModel getPrevBreakdownDate(WorkOrderCriteria defaultParam) throws Exception;
	WorkOrderResultBreakdownModel getWorkOrderResultBreakdown(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultBreakdownCodeModel> getWorkOrderResultBreakdownCodes(@Param("workResultBreakdownId") String workResultBreakdownId, @Param("breakdownResultTypeCd") String breakdownResultTypeCd) throws Exception;
	int insertWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception;
	int updateWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception;
	int deleteWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception;
	int deleteWorkOrderResultBreakdownCode(WorkOrderResultBreakdownModel model) throws Exception;
	int insertWorkOrderResultBreakdownCode(WorkOrderResultBreakdownCodeModel model) throws Exception;

	WorkOrderResultWorkDailyModel getWorkOrderResultWorkDaily(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception;
	int updateWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception;

	List<WorkOrderPlanWorkerModel> getWorkOrderResultWorkerAndDaily(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers2(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderResultWorkerDailyModel> getWorkOrderResultDailies(WorkOrderCriteria defaultParam) throws Exception;

	List<WorkOrderResultMaintanenceCostModel> getWorkOrderResultMaintanenceCosts(WorkOrderCriteria defaultParam) throws Exception;

}
