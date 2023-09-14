package com.psm.boot.sts.service;

import com.psm.boot.sts.controller.StatisticalCriteria;
import com.psm.boot.sts.mapper.StatisticalMapper;
import com.psm.boot.sts.model.CheckStatusModel;
import com.psm.boot.sts.model.StatisticalModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class StatisticalService {
    @Autowired
   	private StatisticalMapper statisticalMapper;

    public List<StatisticalModel> getWOMonthCount(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getWOMonthCount(defaultParam);
    }
    public List<CheckStatusModel> getCheckStatus(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getCheckStatus(defaultParam);
    }
    public List<StatisticalModel> getMonthRepairCost(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getMonthRepairCost(defaultParam);
    }
    public List<StatisticalModel> getMonthBreakTime(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getMonthBreakTime(defaultParam);
    }
    public List<HashMap<String, Object>> getEquipmentMttrMtbf(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getEquipmentMttrMtbf(defaultParam);
    }
    public List<HashMap<String, Object>> getEquipmentMttrMtbfGraph(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getEquipmentMttrMtbfGraph(defaultParam);
    }
    public List<HashMap<String, Object>> getPmYearGraph(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getPmYearGraph(defaultParam);
    }
    public List<HashMap<String, Object>> getPmMonthGraph(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getPmMonthGraph(defaultParam);
    }
    public List<HashMap<String, Object>> getPmDept(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getPmDept(defaultParam);
    }
    public List<StatisticalModel> getMonthLocationTypeBreakCount(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getMonthLocationTypeBreakCount(defaultParam);
    }
    public List<StatisticalModel> getMonthDeptBreakCount(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getMonthDeptBreakCount(defaultParam);
    }
    public List<StatisticalModel> getMonthEquipTypeBreakCount(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getMonthEquipTypeBreakCount(defaultParam);
    }
    public List<StatisticalModel> getMonthBreakTypeBreakCount(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getMonthBreakTypeBreakCount(defaultParam);
    }
    public List<HashMap<String, Object>> getMonthEquipBreakCount(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getMonthEquipBreakCount(defaultParam);
    }
    public List<HashMap<String, Object>> getEquipCheckStatus(StatisticalCriteria defaultParam) throws Exception {
        return statisticalMapper.getEquipCheckStatus(defaultParam);
    }
}
