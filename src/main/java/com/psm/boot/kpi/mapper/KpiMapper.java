package com.psm.boot.kpi.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.kpi.controller.KpiCriteria;
import com.psm.boot.kpi.model.*;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

@DefaultConnMapper
public interface KpiMapper {
	List<HashMap<String, Object>> getStrengthBreakRate(KpiCriteria defaultParam) throws Exception;
	List<HashMap<String, Object>> getFrequencyBreakRate(KpiCriteria defaultParam) throws Exception;
	List<HashMap<String, Object>> getOperationRate(KpiCriteria defaultParam) throws Exception;
	List<HashMap<String, Object>> getPmRate(KpiCriteria defaultParam) throws Exception;
	// 법규등록부 구분
    List<KpiMstDetailModel> getKpiMsts(KpiCriteria defaultParam) throws Exception;
	int insertKpiMst(KpiMstModel model) throws Exception;
	int updateKpiMst(KpiMstModel model) throws Exception;
     // 법규등록부 항목
	List<KpiMstDetailModel> getKpiMstDetails(KpiCriteria defaultParam) throws Exception;
	int insertKpiMstDetail(KpiMstDetailModel model) throws Exception;
	int updateKpiMstDetail(KpiMstDetailModel model) throws Exception;

	 // 안전보건목표
	 List<KpiTargetModel> getKpiTargets(KpiCriteria defaultParam) throws Exception;
	 KpiTargetModel getKpiTarget(KpiCriteria defaultParam) throws Exception;
	 int insertKpiTarget(KpiTargetModel model) throws Exception;
	 int updateKpiTarget(KpiTargetModel model) throws Exception;
	 int deleteKpiTarget(@Param("kpiTargetId") String kpiTargetId) throws Exception;
	 // 안전보건목표 추진계획
	 List<KpiTargetPlanModel> getKpiTargetPlans(KpiCriteria defaultParam) throws Exception;
	 KpiTargetPlanModel getKpiTargetPlan(KpiCriteria defaultParam) throws Exception;
	 int insertKpiTargetPlan(KpiTargetPlanModel model) throws Exception;
	 int updateKpiTargetPlan(KpiTargetPlanModel model) throws Exception;
	 int deleteKpiTargetPlan(@Param("kpiTargetPlanId") String kpiTargetPlanId) throws Exception;
	 int deleteKpiTargetPlanAll(@Param("kpiTargetId") String kpiTargetId) throws Exception;
	 // 안전보건목표 추진결과
	 List<KpiTargetResultModel> getKpiTargetResults(KpiCriteria defaultParam) throws Exception;
	 int insertKpiTargetResult(KpiTargetResultModel model) throws Exception;
	 int updateKpiTargetResult(KpiTargetResultModel model) throws Exception;
	 int deleteKpiTargetResult(@Param("KpiTargetResultId") String KpiTargetResultId) throws Exception;
	 int deleteKpiTargetResultPlanAll(@Param("kpiTargetPlanId") String kpiTargetPlanId) throws Exception;
	 int deleteKpiTargetResultAll(@Param("kpiTargetId") String kpiTargetId) throws Exception;
}
