package com.psm.boot.sts.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sts.controller.StatisticalCriteria;
import com.psm.boot.sts.model.CheckStatusModel;
import com.psm.boot.sts.model.StatisticalModel;

import java.util.HashMap;
import java.util.List;

@DefaultConnMapper
public interface StatisticalMapper {

    List<StatisticalModel> getWOMonthCount(StatisticalCriteria defaultParam) throws Exception;
    List<CheckStatusModel> getCheckStatus(StatisticalCriteria defaultParam) throws Exception;
    List<StatisticalModel> getMonthRepairCost(StatisticalCriteria defaultParam) throws Exception;
    List<StatisticalModel> getMonthBreakTime(StatisticalCriteria defaultParam) throws Exception;
    List<HashMap<String, Object>> getEquipmentMttrMtbf(StatisticalCriteria defaultParam) throws Exception;
    List<HashMap<String, Object>> getEquipmentMttrMtbfGraph(StatisticalCriteria defaultParam) throws Exception;
    List<HashMap<String, Object>> getPmYearGraph(StatisticalCriteria defaultParam) throws Exception;
    List<HashMap<String, Object>> getPmMonthGraph(StatisticalCriteria defaultParam) throws Exception;
    List<HashMap<String, Object>> getPmDept(StatisticalCriteria defaultParam) throws Exception;
    List<StatisticalModel> getMonthLocationTypeBreakCount(StatisticalCriteria defaultParam) throws Exception;
    List<StatisticalModel> getMonthDeptBreakCount(StatisticalCriteria defaultParam) throws Exception;
    List<StatisticalModel> getMonthEquipTypeBreakCount(StatisticalCriteria defaultParam) throws Exception;
    List<StatisticalModel> getMonthBreakTypeBreakCount(StatisticalCriteria defaultParam) throws Exception;
    List<HashMap<String, Object>> getMonthEquipBreakCount(StatisticalCriteria defaultParam) throws Exception;
    List<HashMap<String, Object>> getEquipCheckStatus(StatisticalCriteria defaultParam) throws Exception;

}
