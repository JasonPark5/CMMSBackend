package com.psm.boot.pm.service;

import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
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
		model.setEquipList(pmMstMapper.getPmMstEquips(defaultParam));
    	return model;
    }
	@Transactional
	public String insertPmMst(PmMstAllModel model) throws Exception {
		pmMstMapper.insertPmMst(model);
		subSave(model);
		return model.getPmMstId();
	}	
	@Transactional
	public String updatePmMst(PmMstAllModel model) throws Exception {
		pmMstMapper.updatePmMst(model);
		subSave(model);
		return model.getPmMstId();
	}	
	@Transactional
	public int deletePmMst(String pmMstId) throws Exception {
		return pmMstMapper.deletePmMst(pmMstId);
	}
	@Transactional
	public void subSave(PmMstAllModel model) throws Exception {
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (PmMstEquipModel equipModel : model.getEquipList()) {
				if ("C".equals(equipModel.getEditFlag())) {
					equipModel.setPmMstId(model.getPmMstId());
					pmMstMapper.insertPmMstEquip(equipModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteEquipList())) {
			for (PmMstEquipModel equipModel : model.getDeleteEquipList()) {
				pmMstMapper.deletePmMstEquip(equipModel);
			}
		}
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
}
