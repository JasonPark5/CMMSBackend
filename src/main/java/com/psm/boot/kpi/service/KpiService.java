package com.psm.boot.kpi.service;

import com.psm.boot.kpi.controller.KpiCriteria;
import com.psm.boot.kpi.mapper.KpiMapper;
import com.psm.boot.kpi.model.*;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;

@Service
public class KpiService {
	@Autowired
	private KpiMapper kpiMapper;

	public List<KpiTargetModel> getKpiTargetYear(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getKpiTargetYear(defaultParam);
	}

	public List<KpiTargetModel> getKpiTargets(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getKpiTargets(defaultParam);
	}
	@Transactional
	public int saveKpiTarget(List<KpiTargetModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			kpiMapper.deleteKpiTarget(models.get(0).getTargetYear());
			for (KpiTargetModel model : models) {
				kpiMapper.insertKpiTarget(model);
			}
		}
		return 1;
	}
    public List<HashMap<String, Object>> getStrengthBreakRate(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getStrengthBreakRate(defaultParam);
    }
    public List<HashMap<String, Object>> getFrequencyBreakRate(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getFrequencyBreakRate(defaultParam);
    }
    public List<HashMap<String, Object>> getOperationRate(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getOperationRate(defaultParam);
    }
    public List<HashMap<String, Object>> getPmRate(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getPmRate(defaultParam);
    }

}
