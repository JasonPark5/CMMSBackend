package com.psm.boot.min.mapper;

import java.util.List;

import com.psm.boot.min.controller.EquipmentCausePreventionCriteria;
import com.psm.boot.min.model.*;
import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.model.EquipmentModel;
import com.psm.boot.min.controller.DailyCriteria;
import com.psm.boot.min.controller.EquipmentInspectionCriteria;
import com.psm.boot.min.controller.EquipmentResultItemCriteria;

@DefaultConnMapper
public interface EquipmentPlanMapper {
    List<EquipmentImportantCycleModel> getCheckCycles(EquipmentInspectionCriteria defaultParam) throws Exception;
    List<AnnualInspectionModel> getAnnauls(EquipmentInspectionCriteria defaultParam) throws Exception;
    List<EquipmentPlanModel> getAnnaul(EquipmentInspectionCriteria defaultParam) throws Exception;
    List<EquipmentPlanModel> getPlans(EquipmentInspectionCriteria defaultParam) throws Exception;
    EquipmentPlanModel getPlan(EquipmentInspectionCriteria defaultParam) throws Exception;
    EquipmentPlanModel getFindPlan(EquipmentInspectionCriteria defaultParam) throws Exception;
    int insertPlan(EquipmentPlanModel equipmentPlan) throws Exception;
    int updatePlan(EquipmentPlanModel equipmentPlan) throws Exception;
    int updateRecentDateEquipment(EquipmentPlanModel equipmentPlan) throws Exception;
    int updateRecentDateEquipmentSec(EquipmentPlanModel equipmentPlan) throws Exception;
    int completePlan(EquipmentPlanModel equipmentPlan) throws Exception;
    int deletePlan(@Param("minEquipmentCheckId") String minEquipmentCheckId) throws Exception;
    List<EquipmentResultModel> getResults(EquipmentResultItemCriteria defaultParam) throws Exception;
    List<EquipmentResultModel> getNewResults(EquipmentResultItemCriteria defaultParam) throws Exception;
    int insertResult(EquipmentResultModel equipmentResult) throws Exception;
    int updateResult(EquipmentResultModel equipmentResult) throws Exception;
    int deleteResult(@Param("minEquipmentCheckId") String minEquipmentCheckId) throws Exception;

    List<EquipmentImproveModel> getEquipmentCheckImproves(EquipmentCausePreventionCriteria defaultParam) throws Exception;
    List<EquipmentImproveModel> getEquipmentSecCheckImproves(EquipmentCausePreventionCriteria defaultParam) throws Exception;
    int insertEquipmentCheckImprove(EquipmentImproveModel defaultParam) throws Exception;
    int updateEquipmentCheckImprove(EquipmentImproveModel defaultParam) throws Exception;
    int deleteEquipmentCheckImprove(@Param("equipImproveId") String equipImproveId) throws Exception;
    int deleteAllEquipmentCheckImprove(@Param("minEquipmentCheckId") String minEquipmentCheckId) throws Exception;

    List<DailyModel> getDailyPlans(DailyCriteria defaultParam) throws Exception;
    DailyModel getDailyPlan(DailyCriteria defaultParam) throws Exception;
    int insertDailyPlan(DailyModel dailyModel) throws Exception;
    int updateDailyPlan(DailyModel dailyModel) throws Exception;
    int completeDailyPlan(DailyModel dailyModel) throws Exception;
    int updateDailyPlanStatus(@Param("dailyCheckId") String dailyCheckId) throws Exception;
    int deleteDailyPlan(@Param("dailyCheckId") String dailyCheckId) throws Exception;
    List<DailyResultModel> getDailyResults(DailyCriteria defaultParam) throws Exception;
    int insertDailyResult(DailyResultModel dailyResultModel) throws Exception;
    int updateDailyResult(DailyResultModel dailyResultModel) throws Exception;
    int deleteDailyResult(@Param("dailyCheckResultId") String dailyCheckResultId) throws Exception;

    List<DailyResultModel> getDailyNewResult(DailyCriteria defaultParam) throws Exception;

    DailyModel getFindDailyPlan(DailyCriteria defaultParam) throws Exception;
    List<EquipmentModel> getMobileDailyEquipments(DailyCriteria defaultParam) throws Exception;

    List<DailyImproveModel> getDailyImproves(DailyCriteria defaultParam) throws Exception;
    List<DailyImproveModel> getDeleteDailyImproves(@Param("dailyCheckId") String dailyCheckId) throws Exception;
    int deleteInspectionImprove(@Param("sopImprovementId") String sopImprovementId) throws Exception;
}
