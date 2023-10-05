package com.psm.boot.kpi.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.kpi.controller.KpiCriteria;
import com.psm.boot.kpi.model.KpiMstDetailModel;
import com.psm.boot.kpi.model.KpiMstModel;

import java.util.HashMap;
import java.util.List;

@DefaultConnMapper
public interface KpiMapper {
	List<HashMap<String, Object>> getOperationRate(KpiCriteria defaultParam) throws Exception;
	// 법규등록부 구분
    List<KpiMstDetailModel> getKpiMsts(KpiCriteria defaultParam) throws Exception;
	int insertKpiMst(KpiMstModel model) throws Exception;
	int updateKpiMst(KpiMstModel model) throws Exception;
     // 법규등록부 항목
	List<KpiMstDetailModel> getKpiMstDetails(KpiCriteria defaultParam) throws Exception;
	int insertKpiMstDetail(KpiMstDetailModel model) throws Exception;
	int updateKpiMstDetail(KpiMstDetailModel model) throws Exception;
}
