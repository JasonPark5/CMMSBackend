package com.psm.boot.wod.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.model.WorkOrderDailyPlanModel;
import com.psm.boot.wod.model.WorkOrderPlanCalendarModel;
import com.psm.boot.wod.model.WorkOrderPlanCostModel;
import com.psm.boot.wod.model.WorkOrderPlanEquipModel;
import com.psm.boot.wod.model.WorkOrderPlanInnerWorkerModel;
import com.psm.boot.wod.model.WorkOrderPlanMaterialModel;
import com.psm.boot.wod.model.WorkOrderPlanModel;
import com.psm.boot.wod.model.WorkOrderPlanServiceModel;
import com.psm.boot.wod.model.WorkOrderPlanWorkModel;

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
	int insertWorkOrderPlan(WorkOrderPlanModel model) throws Exception;
	int updateWorkOrderPlan(WorkOrderPlanModel model) throws Exception;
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
	int insertWorkOrderPlanWork(WorkOrderPlanWorkModel model) throws Exception;
	int updateWorkOrderPlanWork(WorkOrderPlanWorkModel model) throws Exception;
	int deleteWorkOrderPlanWork(WorkOrderPlanWorkModel model) throws Exception;
	List<WorkOrderPlanInnerWorkerModel> getWorkOrderPlanInnerWorkers(WorkOrderCriteria defaultParam) throws Exception;
	int saveWorkOrderPlanInnerWork(WorkOrderPlanInnerWorkerModel model) throws Exception;
	int deleteWorkOrderPlanInnerWork(WorkOrderPlanWorkModel model) throws Exception;

	List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterials(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderPlanMaterialModel> getWorkOrderPlanAllMaterials(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;
	int updateWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;
	int deleteWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;

	List<WorkOrderPlanServiceModel> getWorkOrderPlanServices(WorkOrderCriteria defaultParam) throws Exception;
	List<WorkOrderPlanServiceModel> getWorkOrderPlanAllServices(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;
	int updateWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;
	int deleteWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;

	List<WorkOrderPlanCostModel> getWorkOrderPlanCosts(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanCost(WorkOrderPlanCostModel model) throws Exception;
	int updateWorkOrderPlanCost(WorkOrderPlanCostModel model) throws Exception;
	int deleteWorkOrderPlanCost(WorkOrderPlanCostModel model) throws Exception;
}
