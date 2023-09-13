package com.psm.boot.wod.service;

import java.util.ArrayList;
import java.util.List;

import com.psm.boot.wod.model.*;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.mapper.WorkOrderResultMapper;

@Service
public class WorkOrderResultService {
	@Autowired
	private WorkOrderResultMapper workOrderMapper;
	
    public WorkOrderResultModel getWorkOrderResult(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderResultModel model = workOrderMapper.getWorkOrderResult(defaultParam);
    	model.setPlanDts(new String[]{model.getPlanStartDt(), model.getPlanEndDt()});
    	model.setResultDts(new String[]{model.getResultStartDt(), model.getResultEndDt()});
    	model.setCostList(workOrderMapper.getWorkOrderResultCosts(defaultParam));
		return model;
    }
	// 작업결과별 대상설비
    public List<WorkOrderResultEquipModel> getWorkOrderResultEquips(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultEquips(defaultParam);
    }
	@Transactional
	public int insertWorkOrderResultEquip(List<WorkOrderResultEquipModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultEquipModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				if (dom.getMainEquipFlag().equals("Y")) {
					workOrderMapper.deleteWorkOrderResultEquipByMain(dom);
				}
				result += workOrderMapper.insertWorkOrderResultEquip(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderResultEquip(List<WorkOrderResultEquipModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultEquipModel dom : model) {
			result += workOrderMapper.deleteWorkOrderResultEquip(dom);
		}
		return result;
	}

	// 작업결과 S
    public List<WorkOrderResultWorkModel> getWorkOrderResultWorks(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultWorks(defaultParam);
    }
    public WorkOrderResultWorkModel getWorkOrderResultWork(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderResultWorkModel model = workOrderMapper.getWorkOrderResultWork(defaultParam);
    	model.setWorkDts(new String[]{model.getWorkStartDt(), model.getWorkEndDt()});
    	List<String> mList = new ArrayList<String>();
    	for(WorkOrderResultInnerWorkerModel dom : workOrderMapper.getWorkOrderResultInnerWorkers(defaultParam)) {
    		mList.add(dom.getWorkUserId());
    	}
    	String[] sArrays = (String[]) mList.toArray(new String[mList.size()]);
    	model.setWorkUsers(sArrays);

		model.setMaterialList(workOrderMapper.getWorkOrderResultMaterials(defaultParam));
		model.setServiceList(workOrderMapper.getWorkOrderResultServices(defaultParam));
    	return model;
    }
	@Transactional
	public String insertWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception {
		model.setWorkStartDt(model.getWorkDts()[0]);
		model.setWorkEndDt(model.getWorkDts()[1]);
		int result = workOrderMapper.insertWorkOrderResultWork(model);

		if (model.getWorkUsers() != null) {
			for (String userId : model.getWorkUsers()) {
				if (userId != null) {
					WorkOrderResultInnerWorkerModel dom = new WorkOrderResultInnerWorkerModel();
					dom.setWorkUserId(userId);
					dom.setWorkResultWorkId(model.getWorkResultWorkId());
					dom.setWorkResultId(model.getWorkResultId());
					workOrderMapper.saveWorkOrderResultInnerWork(dom);
				}
			}
		}
		this.subSave(model);
		return model.getWorkResultWorkId();
	}
	@Transactional
	public String updateWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception {
		model.setWorkStartDt(model.getWorkDts()[0]);
		model.setWorkEndDt(model.getWorkDts()[1]);
		int result =workOrderMapper.updateWorkOrderResultWork(model);
		
		if (model.getWorkUsers() != null) {
			workOrderMapper.deleteWorkOrderResultInnerWork(model);
			for (String userId : model.getWorkUsers()) {
				if (userId != null) {
					WorkOrderResultInnerWorkerModel dom = new WorkOrderResultInnerWorkerModel();
					dom.setWorkUserId(userId);
					dom.setWorkResultWorkId(model.getWorkResultWorkId());
					dom.setWorkResultId(model.getWorkResultId());
					workOrderMapper.saveWorkOrderResultInnerWork(dom);
				}
			}
		}
		this.subSave(model);
		return model.getWorkResultWorkId();
	}
	public void subSave(WorkOrderResultWorkModel model) throws Exception {
		if (CollectionUtils.isNotEmpty(model.getMaterialList())) {
			for (WorkOrderResultMaterialModel materialModel : model.getMaterialList()) {
				if ("C".equals(materialModel.getEditFlag())) {
					materialModel.setWorkResultWorkId(model.getWorkResultWorkId());
					workOrderMapper.insertWorkOrderResultMaterial(materialModel);
				} else if ("U".equals(materialModel.getEditFlag())) {
					workOrderMapper.updateWorkOrderResultMaterial(materialModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteMaterialList())) {
			for (WorkOrderResultMaterialModel materialModel : model.getMaterialList()) {
				workOrderMapper.deleteWorkOrderResultMaterial(materialModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getServiceList())) {
			for (WorkOrderResultServiceModel serviceModel : model.getServiceList()) {
				if ("C".equals(serviceModel.getEditFlag())) {
					serviceModel.setWorkResultWorkId(model.getWorkResultWorkId());
					workOrderMapper.insertWorkOrderResultService(serviceModel);
				} else if ("U".equals(serviceModel.getEditFlag())) {
					workOrderMapper.updateWorkOrderResultService(serviceModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteServiceList())) {
			for (WorkOrderResultServiceModel serviceModel : model.getDeleteServiceList()) {
				workOrderMapper.deleteWorkOrderResultService(serviceModel);
			}
		}
	}
	@Transactional
	public int deleteWorkOrderResultWork(String workResultWorkId) throws Exception {
		WorkOrderResultWorkModel model = new WorkOrderResultWorkModel();
		model.setWorkResultWorkId(workResultWorkId);
		return workOrderMapper.deleteWorkOrderResultWork(model);
	}
	// 작업결과 E

	
	// 작업결과 작업자재
    public List<WorkOrderResultMaterialModel> getWorkOrderResultMaterials(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultMaterials(defaultParam);
    }
	public int saveWorkOrderResultMaterial(List<WorkOrderResultMaterialModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultMaterialModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderResultMaterial(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderResultMaterial(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderResultMaterial(List<WorkOrderResultMaterialModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultMaterialModel dom : model) {
			result += workOrderMapper.deleteWorkOrderResultMaterial(dom);
		}
		return result;
	}
	
	// 작업결과 작업자재
    public List<WorkOrderResultServiceModel> getWorkOrderResultServices(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultServices(defaultParam);
    }
	public int saveWorkOrderResultService(List<WorkOrderResultServiceModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultServiceModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderResultService(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderResultService(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderResultService(List<WorkOrderResultServiceModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultServiceModel dom : model) {
			result += workOrderMapper.deleteWorkOrderResultService(dom);
		}
		return result;
	}
	
	@Transactional
	public void insertWorkOrderResult(WorkOrderResultModel model) throws Exception {
		model.setResultStartDt(model.getResultDts()[0]);
		model.setResultEndDt(model.getResultDts()[1]);
		workOrderMapper.insertWorkOrderResult(model);
		saveWorkOrderResultCost(model.getWorkResultId(), model.getCostList());
	}	
	@Transactional
	public void updateWorkOrderResult(WorkOrderResultModel model) throws Exception {
		model.setResultStartDt(model.getResultDts()[0]);
		model.setResultEndDt(model.getResultDts()[1]);
		workOrderMapper.updateWorkOrderResult(model);
		saveWorkOrderResultCost(model.getWorkResultId(), model.getCostList());
	}	
	@Transactional
	public int deleteWorkOrderResult(String workPlanId) throws Exception {
		WorkOrderResultModel model = new WorkOrderResultModel();
		model.setWorkPlanId(workPlanId);
		workOrderMapper.deleteWorkOrderResultAll(model);
		return workOrderMapper.deleteWorkOrderResult(model);
	}
	
    public WorkOrderResultBreakdownModel getPrevBreakdownDate(WorkOrderCriteria defaultParam) throws Exception {
    	return workOrderMapper.getPrevBreakdownDate(defaultParam);
    }

	// 작업결과 고장정보
    public WorkOrderResultBreakdownModel getWorkOrderResultBreakdown(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderResultBreakdownModel model = workOrderMapper.getWorkOrderResultBreakdown(defaultParam);
    	if (model != null) {
        	defaultParam.setWorkResultBreakdownId(model.getWorkResultBreakdownId());
        	model.setActionList(workOrderMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "ACTION"));
        	model.setCauseList(workOrderMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "CAUSE"));
        	model.setPhenomenonList(workOrderMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "PHENOMENON"));
        	model.setActions(new String[] {});
        	model.setCauses(new String[] {});
        	model.setPhenomenons(new String[] {});
        	return model;
    	} else {
    		WorkOrderResultBreakdownModel modelsave = new WorkOrderResultBreakdownModel();
    		modelsave.setRegUserId(defaultParam.getUserId());
    		modelsave.setWorkResultId(defaultParam.getWorkResultId());
    		modelsave.setEquipmentCd(defaultParam.getEquipmentCd());
    		modelsave.setBreakdownFlag("N");
    		workOrderMapper.insertWorkOrderResultBreakdown(modelsave);
        	return modelsave;
    	}
    }
	@Transactional
	public int insertWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception {
		int result = workOrderMapper.insertWorkOrderResultBreakdown(model);
		for(WorkOrderResultBreakdownCodeModel dom: model.getActionList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		for(WorkOrderResultBreakdownCodeModel dom: model.getCauseList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		for(WorkOrderResultBreakdownCodeModel dom: model.getPhenomenonList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		return result;
	}
	@Transactional
	public int updateWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception {
		int result = workOrderMapper.updateWorkOrderResultBreakdown(model);
		workOrderMapper.deleteWorkOrderResultBreakdownCode(model);
		for(WorkOrderResultBreakdownCodeModel dom: model.getActionList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		for(WorkOrderResultBreakdownCodeModel dom: model.getCauseList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		for(WorkOrderResultBreakdownCodeModel dom: model.getPhenomenonList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		return result;
	}

    public WorkOrderResultWorkDailyModel getWorkOrderResultWorkDaily(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderResultWorkDailyModel model = workOrderMapper.getWorkOrderResultWorkDaily(defaultParam);
    	List<String> mList = new ArrayList<String>();
    	for(WorkOrderResultInnerWorkerDailyModel dom : workOrderMapper.getWorkOrderResultInnerWorkersDaily(defaultParam)) {
    		mList.add(dom.getWorkUserId());
    	}
    	String[] sArrays = (String[]) mList.toArray(new String[mList.size()]);
    	model.setWorkUserList(sArrays);
    	return model;
    }
	@Transactional
	public WorkOrderResultWorkDailyModel insertWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception {
		workOrderMapper.insertWorkOrderResultWorkDaily(model);

		if (model.getWorkUserList() != null) {
			for (String userId : model.getWorkUserList()) {
				if (userId != null) {
					WorkOrderResultInnerWorkerDailyModel dom = new WorkOrderResultInnerWorkerDailyModel();
					dom.setWorkUserId(userId);
					dom.setWorkResultDailyId(model.getWorkResultDailyId());
					dom.setWorkResultWorkId(model.getWorkResultWorkId());
					workOrderMapper.saveWorkOrderResultInnerWorkDaily(dom);
				}
			}
		}
		return model;
	}
	@Transactional
	public WorkOrderResultWorkDailyModel updateWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception {
		if ("WDRC999999".equals(model.getWorkEndFlag())) { // 작업삭제 시
			workOrderMapper.insertWorkOrderResultWorkDaily(model);
		} else {
			workOrderMapper.updateWorkOrderResultWorkDaily(model);
			
			if (model.getWorkUserList() != null) {
				workOrderMapper.deleteWorkOrderResultInnerWorkDaily(model);
				for (String userId : model.getWorkUserList()) {
					if (userId != null) {
						WorkOrderResultInnerWorkerDailyModel dom = new WorkOrderResultInnerWorkerDailyModel();
						dom.setWorkUserId(userId);
						dom.setWorkResultDailyId(model.getWorkResultDailyId());
						dom.setWorkResultWorkId(model.getWorkResultWorkId());
						workOrderMapper.saveWorkOrderResultInnerWorkDaily(dom);
					}
				}
			}
		}
		return model;
	}

	// 정산규칙
    public List<WorkOrderResultCostModel> getWorkOrderResultCosts(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultCosts(defaultParam);
    }
	public int saveWorkOrderResultCost(String workResultId, List<WorkOrderResultCostModel> model) throws Exception {
		int result = 0;
		if (model.size() > 0) {
			for (WorkOrderResultCostModel dom : model) {
				dom.setWorkResultId(workResultId);
				if (dom.getEditFlag().equals("C")) {
					result += workOrderMapper.insertWorkOrderResultCost(dom);
				} else if (dom.getEditFlag().equals("U")) {
					result += workOrderMapper.updateWorkOrderResultCost(dom);
				}
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderResultCost(List<WorkOrderResultCostModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultCostModel dom : model) {
			result += workOrderMapper.deleteWorkOrderResultCost(dom);
		}
		return result;
	}

    public List<WorkOrderResultMaintanenceCostModel> getWorkOrderResultMaintanenceCosts(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultMaintanenceCosts(defaultParam);
    }
	public WorkOrderResultWorkSubModel getWorkOrderResultAllSubs(WorkOrderCriteria defaultParam) throws Exception {
		WorkOrderResultWorkSubModel subModel = new WorkOrderResultWorkSubModel();
		subModel.setMaterialList(workOrderMapper.getWorkOrderResultAllMaterials(defaultParam));
		subModel.setServiceList(workOrderMapper.getWorkOrderResultAllServices(defaultParam));
		return subModel;
	}
}
