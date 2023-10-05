package com.psm.boot.kpi.service;

import com.psm.boot.kpi.controller.KpiCriteria;
import com.psm.boot.kpi.mapper.KpiMapper;
import com.psm.boot.kpi.model.KpiMstDetailModel;
import com.psm.boot.kpi.model.KpiMstModel;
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

    public List<HashMap<String, Object>> getOperationRate(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getOperationRate(defaultParam);
    }
	public List<KpiMstDetailModel> getKpiMsts(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getKpiMsts(defaultParam);
	}
	 @Transactional
	 public int saveKpiMst(List<KpiMstModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (KpiMstModel model : models) {
				if ("C".equals(model.getEditFlag())) {
					kpiMapper.insertKpiMst(model);
				} else {
					kpiMapper.updateKpiMst(model);
				}
				if (CollectionUtils.isNotEmpty(model.getItems())) {
					for (KpiMstDetailModel item : model.getItems()) {
						if ("U".equals(item.getEditFlag())) {
							kpiMapper.updateKpiMstDetail(item);
						} else if ("C".equals(item.getEditFlag())) {
							item.setKpiMstId(model.getKpiMstId());
							kpiMapper.insertKpiMstDetail(item);
						}
					}
				}
			}
		}
		return 1;
	 }
	public List<KpiMstDetailModel> getKpiMstDetails(KpiCriteria defaultParam) throws Exception {
		return kpiMapper.getKpiMstDetails(defaultParam);
	}

	 @Transactional
	 public int saveKpiMstDetail(List<KpiMstDetailModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (KpiMstDetailModel model : models) {
				if ("U".equals(model.getEditFlag())) {
					kpiMapper.updateKpiMstDetail(model);
				} else if ("C".equals(model.getEditFlag())) {
					kpiMapper.insertKpiMstDetail(model);
				}
			}
		}
		return 1;
	 }
}
