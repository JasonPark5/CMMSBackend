package com.psm.boot.wod.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.model.WorkOrderPlanCalendarModel;
import com.psm.boot.wod.model.WorkOrderPlanCopyModel;
import com.psm.boot.wod.model.WorkOrderPlanMaterialModel;
import com.psm.boot.wod.model.WorkOrderPlanModel;
import com.psm.boot.wod.model.WorkOrderPlanServiceModel;
import com.psm.boot.wod.model.WorkOrderPlanStepModel;
import com.psm.boot.wod.model.WorkOrderPlanSwpModel;
import com.psm.boot.wod.model.WorkOrderPlanToolModel;
import com.psm.boot.wod.model.WorkOrderPlanWorkerModel;
import com.psm.boot.wod.model.WorkOrderPlanWorkerSwsModel;
import com.psm.boot.wod.model.WorkOrderResultMaterialModel;
import com.psm.boot.wod.model.WorkOrderResultModel;
import com.psm.boot.wod.model.WorkOrderResultServiceModel;
import com.psm.boot.wod.model.WorkOrderResultToolModel;
import com.psm.boot.wod.model.WorkOrderResultWorkerModel;

@DefaultConnMapper
public interface WorkOrderMapper {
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
	

	List<WorkOrderPlanStepModel> getWorkOrderPlanSteps(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanStep(WorkOrderPlanStepModel model) throws Exception;
	int updateWorkOrderPlanStep(WorkOrderPlanStepModel model) throws Exception;
	int deleteWorkOrderPlanStep(WorkOrderPlanStepModel model) throws Exception;

	List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterials(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;
	int updateWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;
	int deleteWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;

	List<WorkOrderPlanServiceModel> getWorkOrderPlanServices(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;
	int updateWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;
	int deleteWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;

	List<WorkOrderPlanWorkerModel> getWorkOrderPlanWorkers(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;
	int updateWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;
	int deleteWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;

	List<WorkOrderPlanWorkerSwsModel> getWorkOrderPlanWorkerSwss(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanWorkerSws(WorkOrderPlanWorkerSwsModel model) throws Exception;

	List<WorkOrderPlanToolModel> getWorkOrderPlanTools(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;
	int updateWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;
	int deleteWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;
	
	// 작업결과
	int saveWorkOrderResultMstByPlan(WorkOrderResultModel model) throws Exception;
	int saveWorkOrderResultMaterialByPlan(WorkOrderResultModel model) throws Exception;
	int saveWorkOrderResultServiceByPlan(WorkOrderResultModel model) throws Exception;
	int saveWorkOrderResultWorkerByPlan(WorkOrderResultModel model) throws Exception;
	int saveWorkOrderResultToolByPlan(WorkOrderResultModel model) throws Exception;
	
	WorkOrderResultModel getWorkOrderResult(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResult(WorkOrderResultModel model) throws Exception;
	int updateWorkOrderResult(WorkOrderResultModel model) throws Exception;
	int updateWorkOrderResultEquipStatus(WorkOrderResultModel model) throws Exception;
	int deleteWorkOrderResult(WorkOrderResultModel model) throws Exception;
	int deleteWorkOrderResultAll(WorkOrderResultModel model) throws Exception;

	List<WorkOrderResultMaterialModel> getWorkOrderResultMaterials(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;
	int updateWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;
	int deleteWorkOrderResultMaterial(WorkOrderResultMaterialModel model) throws Exception;

	List<WorkOrderResultServiceModel> getWorkOrderResultServices(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;
	int updateWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;
	int deleteWorkOrderResultService(WorkOrderResultServiceModel model) throws Exception;

	List<WorkOrderResultWorkerModel> getWorkOrderResultWorkers(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;
	int updateWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;
	int deleteWorkOrderResultWorker(WorkOrderResultWorkerModel model) throws Exception;

	List<WorkOrderResultToolModel> getWorkOrderResultTools(WorkOrderCriteria defaultParam) throws Exception;
	int insertWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;
	int updateWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;
	int deleteWorkOrderResultTool(WorkOrderResultToolModel model) throws Exception;

	int insertWorkOrderPlanSwp(WorkOrderPlanSwpModel model) throws Exception;
	int deleteWorkOrderPlanSwp(WorkOrderPlanSwpModel model) throws Exception;
	
	// 작업계획 복사처리
	int saveWorkOrderPlanMstByCopy(WorkOrderPlanCopyModel model) throws Exception;
	int saveWorkOrderPlanStepByCopy(WorkOrderPlanCopyModel model) throws Exception;
	int saveWorkOrderPlanMaterialByCopy(WorkOrderPlanCopyModel model) throws Exception;
	int saveWorkOrderPlanServiceByCopy(WorkOrderPlanCopyModel model) throws Exception;
	int saveWorkOrderPlanWorkerByCopy(WorkOrderPlanCopyModel model) throws Exception;
	int saveWorkOrderPlanToolByCopy(WorkOrderPlanCopyModel model) throws Exception;
}
