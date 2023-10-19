package com.psm.boot.kpi.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.kpi.controller.KpiCriteria;
import com.psm.boot.kpi.model.*;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

@DefaultConnMapper
public interface KpiMapper {

	List<KpiTargetModel> getKpiTargetYear(KpiCriteria defaultParam) throws Exception;
	List<KpiTargetModel> getKpiTargets(KpiCriteria defaultParam) throws Exception;
	int insertKpiTarget(KpiTargetModel model) throws Exception;
	int updateKpiTarget(KpiTargetModel model) throws Exception;
	int deleteKpiTarget(@Param("targetYear") String targetYear) throws Exception;

	List<HashMap<String, Object>> getStrengthBreakRate(KpiCriteria defaultParam) throws Exception;
	List<HashMap<String, Object>> getFrequencyBreakRate(KpiCriteria defaultParam) throws Exception;
	List<HashMap<String, Object>> getOperationRate(KpiCriteria defaultParam) throws Exception;
	List<HashMap<String, Object>> getPmRate(KpiCriteria defaultParam) throws Exception;


}
