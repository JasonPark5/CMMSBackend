package com.psm.boot.pm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.mapper.PmMstMapper;
import com.psm.boot.pm.model.PmMstEquipModel;
import com.psm.boot.pm.model.PmMstModel;
import com.psm.boot.pm.model.PmMstRecomModel;

@Service
public class PmMstService {
	@Autowired
	private PmMstMapper pmMstMapper;
	
    public List<PmMstModel> getPmMsts(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.getPmMsts(defaultParam);
    }
    public PmMstModel getPmMst(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.getPmMst(defaultParam);
    }
	@Transactional
	public void insertPmMst(PmMstModel model) throws Exception {
		pmMstMapper.insertPmMst(model);
	}	
	@Transactional
	public void updatePmMst(PmMstModel model) throws Exception {
		pmMstMapper.updatePmMst(model);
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
}
