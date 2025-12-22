package com.psm.boot.pm.service;

import java.util.List;

import com.psm.boot.pm.mapper.PmMstMapper;
import com.psm.boot.pm.model.*;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.pm.controller.PmMstCriteria;

@Service
public class PmMstService {
	@Autowired
	private PmMstMapper pmMstMapper;

	public List<PmMstModel> getPmMsts(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.getPmMsts(defaultParam);
	}
	public PmCalendarModel getPmMstsCalendar(PmMstCriteria defaultParam) throws Exception {
		PmCalendarModel model = new PmCalendarModel();
		model.setCalendarList(pmMstMapper.getPmMstsCalendar(defaultParam));
		model.setWorkOrderList(pmMstMapper.getPmWorkOrderCalendar(defaultParam));
		return model;
	}
	public PmMstModel getPmMst(PmMstCriteria defaultParam) throws Exception {
		PmMstModel model = pmMstMapper.getPmMst(defaultParam);
		model.setCostList(pmMstMapper.getPmMstCosts(defaultParam));
		model.setEquipList(pmMstMapper.getPmMstEquipments(defaultParam));
		model.setWorkList(pmMstMapper.getPmMstWorks(defaultParam));
		if (CollectionUtils.isNotEmpty(model.getWorkList())) {
			for (PmMstWorkModel workModel : model.getWorkList()) {
				defaultParam.setPmMstWorkId(workModel.getPmMstWorkId());
				workModel.setMaterialList(pmMstMapper.getPmMstMaterials(defaultParam));
				workModel.setWorkerList(pmMstMapper.getPmMstWorkers(defaultParam));
				workModel.setServiceList(pmMstMapper.getPmMstServices(defaultParam));
			}
		}
		return model;
	}
	@Transactional
	public String insertPmMst(PmMstModel model) throws Exception {
		pmMstMapper.insertPmMst(model);
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (PmMstEquipModel equipmentModel : model.getEquipList()) {
				equipmentModel.setPmMstId(model.getPmMstId());
				equipmentModel.setRegUserId(model.getRegUserId());
				pmMstMapper.insertPmMstEquipment(equipmentModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getCostList())) {
			for (PmMstCostModel costModel : model.getCostList()) {
				costModel.setPmMstId(model.getPmMstId());
				costModel.setRegUserId(model.getRegUserId());
				pmMstMapper.insertPmMstCost(costModel);
			}
		}
		return model.getPmMstId();
	}
	@Transactional
	public String updatePmMst(PmMstModel model) throws Exception {
		pmMstMapper.updatePmMst(model);
		for (PmMstCostModel dom : model.getCostList()) {
			dom.setPmMstId(model.getPmMstId());
			if ("C".equals(dom.getEditFlag())) {
				pmMstMapper.insertPmMstCost(dom);
			} else if ("U".equals(dom.getEditFlag())) {
				pmMstMapper.updatePmMstCost(dom);
			}
		}
		return model.getPmMstId();
	}

	@Transactional
	public int deletePmMst(String PmMstId) throws Exception {
		return pmMstMapper.deletePmMst(PmMstId);
	}
	
	
	@Transactional
	public void copyPmMst(PmMstModel model) throws Exception {
		pmMstMapper.insertPmMst(model);
		PmMstCriteria defaultParam = new PmMstCriteria();
		defaultParam.setPmMstId(model.getPmMstId());
		// 관련설비 저장
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (PmMstEquipModel _dom1 : model.getEquipList()) {
				_dom1.setPmMstId(model.getPmMstId());
				_dom1.setRegUserId(model.getRegUserId());
				pmMstMapper.insertPmMstEquipment(_dom1);
			}
		}
		// 관련 코스트센터 저장
		if (CollectionUtils.isNotEmpty(model.getCostList())) {
			for (PmMstCostModel _dom2 : model.getCostList()) {
				_dom2.setPmMstId(model.getPmMstId());
				_dom2.setRegUserId(model.getRegUserId());
				pmMstMapper.insertPmMstCost(_dom2);
			}
		}
		// 작업계획
		if (CollectionUtils.isNotEmpty(model.getWorkList())) {
			for (PmMstWorkModel _dom3 : model.getWorkList()) {
				_dom3.setPmMstId(model.getPmMstId());
				_dom3.setRegUserId(model.getRegUserId());
				pmMstMapper.insertPmMstWork(_dom3);
				defaultParam.setPmMstWorkId(_dom3.getPmMstWorkId());
				// 작업자
				if (CollectionUtils.isNotEmpty(_dom3.getWorkerList())) {
					for (PmMstWorkerModel _subDom0 : _dom3.getWorkerList()) {
						_subDom0.setPmMstId(model.getPmMstId());
						_subDom0.setPmMstWorkId(_dom3.getPmMstWorkId());
						pmMstMapper.insertPmMstWorker(_subDom0);
					}
				}
				// 서비스
				if (CollectionUtils.isNotEmpty(_dom3.getServiceList())) {
					for (PmMstServiceModel _subDom1 : _dom3.getServiceList()) {
						_subDom1.setPmMstId(model.getPmMstId());
						_subDom1.setPmMstWorkId(_dom3.getPmMstWorkId());
						pmMstMapper.insertPmMstService(_subDom1);
					}
				}
				// 자재
				if (CollectionUtils.isNotEmpty(_dom3.getMaterialList())) {
					for (PmMstMaterialModel _subDom2 : _dom3.getMaterialList()) {
						_subDom2.setPmMstId(model.getPmMstId());
						_subDom2.setPmMstWorkId(_dom3.getPmMstWorkId());
						pmMstMapper.insertPmMstMaterial(_subDom2);
					}
				}
				// 공구비
				if (CollectionUtils.isNotEmpty(_dom3.getToolList())) {
					for (PmMstToolModel _subDom3 : _dom3.getToolList()) {
						_subDom3.setPmMstId(model.getPmMstId());
						_subDom3.setPmMstWorkId(_dom3.getPmMstWorkId());
						pmMstMapper.insertPmMstTool(_subDom3);
					}
				}
			}
		}
	}
	
	// 안전작업표준 작업계획
	public List<PmMstWorkModel> getPmMstWorks(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.getPmMstWorks(defaultParam);
	}
	public PmMstWorkModel getPmMstWork(PmMstCriteria defaultParam) throws Exception {
		PmMstWorkModel workModel = pmMstMapper.getPmMstWork(defaultParam);
		workModel.setMaterialList(pmMstMapper.getPmMstMaterials(defaultParam));
		workModel.setServiceList(pmMstMapper.getPmMstServices(defaultParam));
		workModel.setWorkerList(pmMstMapper.getPmMstWorkers(defaultParam));
		workModel.setToolList(pmMstMapper.getPmMstTools(defaultParam));
		return workModel;
	}
	@Transactional
	public String insertPmMstWork(PmMstWorkModel model) throws Exception {
		pmMstMapper.insertPmMstWork(model);
		this.subSave(model);
		return model.getPmMstWorkId();
	}
	@Transactional
	public String updatePmMstWork(PmMstWorkModel model) throws Exception {
		pmMstMapper.updatePmMstWork(model);
		this.subSave(model);
		return model.getPmMstWorkId();
	}

	@Transactional
	public void subSave(PmMstWorkModel model) throws Exception {
		// 자재
		if (CollectionUtils.isNotEmpty(model.getMaterialList())) {
			for (PmMstMaterialModel materialModel : model.getMaterialList()) {
				materialModel.setPmMstWorkId(model.getPmMstWorkId());
				if ("C".equals(materialModel.getEditFlag())) {
					pmMstMapper.insertPmMstMaterial(materialModel);
				} else if ("U".equals(materialModel.getEditFlag())) {
					pmMstMapper.updatePmMstMaterial(materialModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteMaterialList())) {
			for (PmMstMaterialModel materialModel : model.getDeleteMaterialList()) {
				pmMstMapper.deletePmMstMaterial(materialModel);
			}
		}
		// 서비스
		if (CollectionUtils.isNotEmpty(model.getServiceList())) {
			for (PmMstServiceModel serviceModel : model.getServiceList()) {
				if ("C".equals(serviceModel.getEditFlag())) {
					serviceModel.setPmMstWorkId(model.getPmMstWorkId());
					pmMstMapper.insertPmMstService(serviceModel);
				} else if ("U".equals(serviceModel.getEditFlag())) {
					pmMstMapper.updatePmMstService(serviceModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteServiceList())) {
			for (PmMstServiceModel serviceModel : model.getDeleteServiceList()) {
				pmMstMapper.deletePmMstService(serviceModel);
			}
		}
		// 공구
		if (CollectionUtils.isNotEmpty(model.getToolList())) {
			for (PmMstToolModel toolModel : model.getToolList()) {
				if ("C".equals(toolModel.getEditFlag())) {
					toolModel.setPmMstWorkId(model.getPmMstWorkId());
					pmMstMapper.insertPmMstTool(toolModel);
				} else if ("U".equals(toolModel.getEditFlag())) {
					pmMstMapper.updatePmMstTool(toolModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteToolList())) {
			for (PmMstToolModel toolModel : model.getDeleteToolList()) {
				pmMstMapper.deletePmMstTool(toolModel);
			}
		}
		// 작업자
		if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
			for (PmMstWorkerModel workerModel : model.getWorkerList()) {
				if ("C".equals(workerModel.getEditFlag())) {
					workerModel.setPmMstWorkId(model.getPmMstWorkId());
					pmMstMapper.insertPmMstWorker(workerModel);
				} else if ("U".equals(workerModel.getEditFlag())) {
					pmMstMapper.updatePmMstWorker(workerModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteWorkerList())) {
			for (PmMstWorkerModel workerModel : model.getDeleteWorkerList()) {
				pmMstMapper.deletePmMstWorker(workerModel);
			}
		}
	}

	@Transactional
	public int deletePmMstWork(String pmMstWorkId) throws Exception {
		return pmMstMapper.deletePmMstWork(pmMstWorkId);
	}

	// 안전작업표준 설비
    public List<PmMstEquipModel> getPmMstEquipments(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.getPmMstEquipments(defaultParam);
    }
	@Transactional
	public int insertPmMstEquipment(List<PmMstEquipModel> model) throws Exception {
		int result = 0;
		for (PmMstEquipModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				if (dom.getMainEquipFlag().equals("Y")) {
					pmMstMapper.deletePmMstEquipByMain(dom);
				}
				result += pmMstMapper.insertPmMstEquipment(dom);
			}
		}
		return result;
	}
	@Transactional
	public int deletePmMstEquipment(List<PmMstEquipModel> model) throws Exception {
		int result = 0;
		for (PmMstEquipModel dom : model) {
			result += pmMstMapper.deletePmMstEquipment(dom);
		}
		return result;
	}

	@Transactional
	public int deletePmMstCost(List<PmMstCostModel> model) throws Exception {
		int result = 0;
		for (PmMstCostModel dom : model) {
			result += pmMstMapper.deletePmMstCost(dom);
		}
		return result;
	}
	
	public List<PmRecommCheckModel> recommPmCheck(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.recommPmCheck(defaultParam);
	}

	public List<PmRecommDailyModel> recommPmDaily(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.recommPmDaily(defaultParam);
	}
}
