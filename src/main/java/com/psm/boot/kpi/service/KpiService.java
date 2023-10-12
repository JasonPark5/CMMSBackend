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


	 public List<KpiTargetModel> getKpiTargets(KpiCriteria defaultParam) throws Exception {
		 return kpiMapper.getKpiTargets(defaultParam);
	 }

	 public KpiTargetModel getKpiTarget(KpiCriteria defaultParam, String kpiTargetId) throws Exception {
		defaultParam.setKpiTargetId(kpiTargetId);
		KpiTargetModel data = kpiMapper.getKpiTarget(defaultParam);
		data.setPlans(kpiMapper.getKpiTargetPlans(defaultParam));
		if (CollectionUtils.isNotEmpty(data.getPlans())) {
			for (KpiTargetPlanModel plan : data.getPlans()) {
				defaultParam.setKpiTargetPlanId(plan.getKpiTargetPlanId());
				plan.setResults(kpiMapper.getKpiTargetResults(defaultParam));
			}
		}
		return data;
	 }

	 @Transactional
	 public String insertKpiTarget(KpiTargetModel model) throws Exception {
		kpiMapper.insertKpiTarget(model);

		if (CollectionUtils.isNotEmpty(model.getPlans())) {
			for (KpiTargetPlanModel plan : model.getPlans()) {
				plan.setKpiTargetId(model.getKpiTargetId());
				kpiMapper.insertKpiTargetPlan(plan);
			}
		}
		return model.getKpiTargetId();
	 }

	 @Transactional
	 public String updateKpiTarget(KpiTargetModel model) throws Exception {
		kpiMapper.updateKpiTarget(model);

		if (CollectionUtils.isNotEmpty(model.getPlans())) {
			for (KpiTargetPlanModel plan : model.getPlans()) {
				if ("U".equals(plan.getEditFlag())) {
					kpiMapper.updateKpiTargetPlan(plan);
				} else if ("C".equals(plan.getEditFlag())) {
					plan.setKpiTargetId(model.getKpiTargetId());
					kpiMapper.insertKpiTargetPlan(plan);
				}
			}
		}

		if (CollectionUtils.isNotEmpty(model.getDeletePlans())) {
			for (KpiTargetPlanModel plan : model.getDeletePlans()) {
				kpiMapper.deleteKpiTargetResultPlanAll(plan.getKpiTargetPlanId());
				kpiMapper.deleteKpiTargetPlan(plan.getKpiTargetPlanId());
			}
		}
		return model.getKpiTargetId();
	 }

	 @Transactional
	 public int deleteKpiTarget(String kpiTargetId) throws Exception {
		kpiMapper.deleteKpiTargetResultAll(kpiTargetId);
		kpiMapper.deleteKpiTargetPlanAll(kpiTargetId);
		kpiMapper.deleteKpiTarget(kpiTargetId);
		return 1;
	 }

	 public KpiTargetPlanModel getKpiTargetPlan(KpiCriteria defaultParam) throws Exception {
		 return kpiMapper.getKpiTargetPlan(defaultParam);
	 }

	 public List<KpiTargetResultModel> getKpiTargetResults(KpiCriteria defaultParam) throws Exception {
		 return kpiMapper.getKpiTargetResults(defaultParam);
	 }

	 @Transactional
	 public int saveKpiTargetResult(List<KpiTargetResultModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (KpiTargetResultModel result : models) {
				if ("U".equals(result.getEditFlag())) {
					kpiMapper.updateKpiTargetResult(result);
				} else if ("C".equals(result.getEditFlag())) {
					kpiMapper.insertKpiTargetResult(result);
				}
			}
		}
		return 1;
	 }

	 @Transactional
	 public int deleteKpiTargetResult(List<KpiTargetResultModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (KpiTargetResultModel result : models) {
				kpiMapper.deleteKpiTargetResult(result.getKpiTargetResultId());
			}
		}
		return 1;
	 }
}
