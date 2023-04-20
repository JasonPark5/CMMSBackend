package com.psm.boot.pm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.mapper.PmMstMapper;
import com.psm.boot.pm.model.PmMstAllModel;
import com.psm.boot.pm.model.PmMstEquipModel;
import com.psm.boot.pm.model.PmMstMaterialModel;
import com.psm.boot.pm.model.PmMstModel;
import com.psm.boot.pm.model.PmMstRecomModel;
import com.psm.boot.pm.model.PmMstServiceModel;
import com.psm.boot.pm.model.PmMstStepModel;
import com.psm.boot.pm.model.PmMstToolModel;
import com.psm.boot.pm.model.PmMstWorkerModel;

@Service
public class PmMstService {
	@Autowired
	private PmMstMapper pmMstMapper;
	
    public List<PmMstModel> getPmMsts(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.getPmMsts(defaultParam);
    }
    public PmMstAllModel getPmMst(PmMstCriteria defaultParam) throws Exception {
    	PmMstAllModel model = pmMstMapper.getPmMst(defaultParam);
    	model.setPmSteps(pmMstMapper.getPmSteps(defaultParam));
    	model.setPmWorkers(pmMstMapper.getPmWorkers(defaultParam));
    	model.setPmMaterials(pmMstMapper.getPmMaterials(defaultParam));
    	model.setPmServices(pmMstMapper.getPmServices(defaultParam));
    	model.setPmTools(pmMstMapper.getPmTools(defaultParam));
    	return model;
    }
	@Transactional
	public void insertPmMst(PmMstAllModel model) throws Exception {
		pmMstMapper.insertPmMst(model);
		insertPmMstStep(model.getPmMstId(), model.getPmSteps());
		insertPmMstMaterial(model.getPmMstId(), model.getPmMaterials());
		insertPmMstService(model.getPmMstId(), model.getPmServices());
		insertPmMstWorker(model.getPmMstId(), model.getPmWorkers());
		insertPmMstTool(model.getPmMstId(), model.getPmTools());
	}	
	@Transactional
	public void updatePmMst(PmMstAllModel model) throws Exception {
		pmMstMapper.updatePmMst(model);
		insertPmMstStep(model.getPmMstId(), model.getPmSteps());
		insertPmMstMaterial(model.getPmMstId(), model.getPmMaterials());
		insertPmMstService(model.getPmMstId(), model.getPmServices());
		insertPmMstWorker(model.getPmMstId(), model.getPmWorkers());
		insertPmMstTool(model.getPmMstId(), model.getPmTools());
	}	
	@Transactional
	public int deletePmMst(String pmMstId) throws Exception {
		return pmMstMapper.deletePmMst(pmMstId);
	}
	
    public List<PmMstEquipModel> getPmMstEquips(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.getPmMstEquips(defaultParam);
    }
	@Transactional
	public int insertPmMstEquip(List<PmMstEquipModel> model) throws Exception {
		int result = 0;
		for(PmMstEquipModel dom : model) {
			result += pmMstMapper.insertPmMstEquip(dom);
		}
		return result;
	}
	@Transactional
	public int deletePmMstEquip(List<PmMstEquipModel> model) throws Exception {
		int result = 0;
		for(PmMstEquipModel dom : model) {
			result += pmMstMapper.deletePmMstEquip(dom);
		}
		return result;
	}
	
    public List<PmMstRecomModel> getPmMstRecommends(PmMstCriteria defaultParam) throws Exception {
    	defaultParam.setRecommMonth(defaultParam.getRecommDt().substring(0, 7));
    	defaultParam.setRecommDay(defaultParam.getRecommDt().substring(8, 10));
		return pmMstMapper.getPmMstRecommends(defaultParam);
    }

	// 작업계획 작업단계
	public int insertPmMstStep(String pmMstId, List<PmMstStepModel> model) throws Exception {
		int result = 0;
		for (PmMstStepModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				dom.setPmMstId(pmMstId);
				result += pmMstMapper.insertPmStep(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += pmMstMapper.updatePmStep(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deletePmMstStep(List<PmMstStepModel> model) throws Exception {
		int result = 0;
		for (PmMstStepModel dom : model) {
			result += pmMstMapper.deletePmStep(dom);
		}
		return result;
	}
	
	// 작업계획 작업자재
	public int insertPmMstMaterial(String pmMstId, List<PmMstMaterialModel> model) throws Exception {
		int result = 0;
		for (PmMstMaterialModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				dom.setPmMstId(pmMstId);
				result += pmMstMapper.insertPmMaterial(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += pmMstMapper.updatePmMaterial(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deletePmMstMaterial(List<PmMstMaterialModel> model) throws Exception {
		int result = 0;
		for (PmMstMaterialModel dom : model) {
			result += pmMstMapper.deletePmMaterial(dom);
		}
		return result;
	}

	// 작업계획 작업자재
	public int insertPmMstService(String pmMstId, List<PmMstServiceModel> model) throws Exception {
		int result = 0;
		for (PmMstServiceModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				dom.setPmMstId(pmMstId);
				result += pmMstMapper.insertPmService(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += pmMstMapper.updatePmService(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deletePmMstService(List<PmMstServiceModel> model) throws Exception {
		int result = 0;
		for (PmMstServiceModel dom : model) {
			result += pmMstMapper.deletePmService(dom);
		}
		return result;
	}

	// 작업계획 작업자
	public int insertPmMstWorker(String pmMstId, List<PmMstWorkerModel> model) throws Exception {
		int result = 0;
		for (PmMstWorkerModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				dom.setPmMstId(pmMstId);
				result += pmMstMapper.insertPmWorker(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += pmMstMapper.updatePmWorker(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deletePmMstWorker(List<PmMstWorkerModel> model) throws Exception {
		int result = 0;
		for (PmMstWorkerModel dom : model) {
			result += pmMstMapper.deletePmWorker(dom);
		}
		return result;
	}

	// 작업계획 공구
	public int insertPmMstTool(String pmMstId, List<PmMstToolModel> model) throws Exception {
		int result = 0;
		for (PmMstToolModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				dom.setPmMstId(pmMstId);
				result += pmMstMapper.insertPmTool(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += pmMstMapper.updatePmTool(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deletePmMstTool(List<PmMstToolModel> model) throws Exception {
		int result = 0;
		for (PmMstToolModel dom : model) {
			result += pmMstMapper.deletePmTool(dom);
		}
		return result;
	}
}
