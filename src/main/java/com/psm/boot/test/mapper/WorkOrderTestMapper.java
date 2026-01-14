package com.psm.boot.test.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.test.controller.WorkOrderTestCriteria;
import com.psm.boot.test.model.*;
import com.psm.boot.wod.model.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface WorkOrderTestMapper {
    List<WorkOrderPlanListTestModel> getWorkOrderPlans(WorkOrderTestCriteria defaultParam) throws Exception;
    WorkOrderPlanDetailTestModel getWorkOrderPlanByRequestId(String woRequestId) throws Exception;
    WorkOrderPlanDetailTestModel getWorkOrderPlan(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderPlan(WorkOrderPlanDetailTestModel model) throws Exception;
    void insertWorkOrderPlanEquip(WorkEquipCriteria equipModel) throws Exception;
    void updateWorkOrderPlanStart(WorkOrderPlanDetailTestModel model) throws Exception;
    List<WorkOrderPlanEquipTestModel> getWorkOrderPlanEquips(WorkOrderTestCriteria defaultParam) throws Exception;
    List<WorkOrderPlanWorkTestModel> getWorkOrderPlanWorks(WorkOrderTestCriteria defaultParam) throws Exception;

    void updateWorkOrderPlan(WorkOrderPlanDetailTestModel model) throws Exception;
    void updateWorkOrderPlanEquip(WorkOrderPlanEquipTestModel equipModel);
    void updateWorkOrderPlanCancel(WorkOrderPlanDetailTestModel model) throws Exception;
    void updateWorkOrderPlanByStepAppr(WorkOrderPlanDetailTestModel model) throws Exception;

    void deleteWorkOrderPlanAll(WorkOrderPlanDetailTestModel model) throws Exception;
    int deleteWorkOrderPlan(WorkOrderPlanDetailTestModel model) throws Exception;
    int deleteWorkOrderPlanEquip(WorkOrderPlanEquipTestModel equipModel) throws Exception;

    WorkOrderResultBreakdownTestModel getWorkOrderResultBreakdown(WorkOrderTestCriteria orderCriteria);
    void deleteWorkOrderResultBreakdown(WorkOrderResultBreakdownTestModel breakdownModel);
    void deleteWorkOrderResultBreakdownCode(WorkOrderResultBreakdownTestModel breakdownModel);

    List<WorkOrderPlanWorkTestModel> getWorkOrderPlanWorks2(WorkOrderTestCriteria defaultParam) throws Exception;
    WorkOrderPlanWorkTestModel getWorkOrderPlanWork(WorkOrderTestCriteria defaultParam) throws Exception;
    WorkOrderPlanWorkTestModel getWorkOrderPlanWorkPrint(WorkOrderTestCriteria defaultParam) throws Exception;

    List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterials(WorkOrderTestCriteria defaultParam) throws Exception;
    List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterialsPrint(WorkOrderTestCriteria defaultParam) throws Exception;
    List<WorkOrderPlanMaterialModel> getWorkOrderPlanAllMaterials(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;
    int updateWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;
    int deleteWorkOrderPlanMaterial(WorkOrderPlanMaterialModel model) throws Exception;

    List<WorkOrderPlanServiceModel> getWorkOrderPlanServices(WorkOrderTestCriteria defaultParam) throws Exception;
    List<WorkOrderPlanServiceModel> getWorkOrderPlanServicesPrint(WorkOrderTestCriteria defaultParam) throws Exception;
    List<WorkOrderPlanServiceModel> getWorkOrderPlanAllServices(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;
    int updateWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;
    int deleteWorkOrderPlanService(WorkOrderPlanServiceModel model) throws Exception;

    List<WorkOrderPlanCostTestModel> getWorkOrderPlanCosts(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderPlanCost(WorkOrderPlanCostTestModel model) throws Exception;
    int updateWorkOrderPlanCost(WorkOrderPlanCostTestModel model) throws Exception;
    int deleteWorkOrderPlanCost(WorkOrderPlanCostTestModel model) throws Exception;

    List<WorkOrderPlanToolModel> getWorkOrderPlanTools(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;
    int updateWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;
    int deleteWorkOrderPlanTool(WorkOrderPlanToolModel model) throws Exception;

    List<WorkOrderPlanSpareModel> getWorkOrderPlanSpares(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderPlanSpare(WorkOrderPlanSpareModel model) throws Exception;
    int updateWorkOrderPlanSpare(WorkOrderPlanSpareModel model) throws Exception;
    int deleteWorkOrderPlanSpare(WorkOrderPlanSpareModel model) throws Exception;

    List<WorkOrderPlanWorkerModel> getWorkOrderPlanWorkers(WorkOrderTestCriteria defaultParam) throws Exception;
    List<WorkOrderPlanWorkerModel> getWorkOrderPlanAllWorkers(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;
    int updateWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;
    int deleteWorkOrderPlanWorker(WorkOrderPlanWorkerModel model) throws Exception;

    List<WorkOrderPlanWorkerDailyModel> getWorkOrderPlanDailies(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderPlanDaily(WorkOrderPlanWorkerDailyModel model) throws Exception;
    int deleteWorkOrderPlanDailies(@Param("workPlanWorkerId") String workPlanWorkerId) throws Exception;

    List<WorkOrderDailyPlanModel> getWorkOrderDailyPlans(WorkOrderTestCriteria defaultParam) throws Exception;
    void updateWorkOrderPlanByStep(WorkOrderPlanDetailTestModel model) throws Exception;
    WorkOrderPlanDetailTestModel getWorkOrderPlanInstruct(WorkOrderTestCriteria defaultParam) throws Exception;

    void updateWorkOrderPlanInstruct(WorkOrderPlanDetailTestModel planModel) throws Exception;
    int updateWorkOrderPlanWorkInstruct(WorkOrderPlanWorkTestModel workModel) throws Exception;

    List<WorkOrderPlanCalendarModel> getWorkOrderPlansCalendar(WorkOrderTestCriteria defaultParam) throws Exception;
    WorkOrderPlanDetailTestModel getWorkResultPlan(WorkOrderTestCriteria defaultParam) throws Exception;
    WorkOrderPlanDetailTestModel getWorkOrderFindPlan(WorkOrderTestCriteria defaultParam) throws Exception;

    int insertWorkOrderPlanWork(WorkOrderPlanWorkTestModel model) throws Exception;
    int updateWorkOrderPlanReciptFlag(WorkOrderPlanDetailTestModel model) throws Exception;
    int updateWorkOrderPlanWork(WorkOrderPlanWorkTestModel model) throws Exception;
    int deleteWorkOrderPlanWork(WorkOrderPlanWorkTestModel model) throws Exception;
    List<WorkOrderResultMaintanenceCostModel> getWorkOrderResultMaintanenceCosts(WorkOrderTestCriteria defaultParam) throws Exception;
    int insertWorkOrderResultBreakdown(WorkOrderResultBreakdownTestModel model) throws Exception;
    void insertWorkOrderResultBreakdownCode(WorkOrderResultBreakdownCodeTestModel model) throws Exception;
    int updateWorkOrderResultBreakdown(WorkOrderResultBreakdownTestModel model) throws Exception;
    List<WorkOrderResultBreakdownCodeTestModel> getWorkOrderResultBreakdownCodes(String workResultBreakdownId, String action) throws Exception;
    WorkOrderResultBreakdownTestModel getPrevBreakdownDate(WorkOrderTestCriteria defaultParam) throws Exception;
}
