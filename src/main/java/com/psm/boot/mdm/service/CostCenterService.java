package com.psm.boot.mdm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.mdm.controller.CostCenterCriteria;
import com.psm.boot.mdm.mapper.CostCenterMapper;
import com.psm.boot.mdm.model.CostCenterModel;

@Service
public class CostCenterService {
	@Autowired
	private CostCenterMapper costCenterMapper;

    public List<CostCenterModel> getCostCenters(CostCenterCriteria defaultParam) throws Exception {
		return costCenterMapper.getCostCenters(defaultParam);
    }
    public CostCenterModel getCostCenter(CostCenterCriteria defaultParam) throws Exception {
		return costCenterMapper.getCostCenter(defaultParam);
    }
	@Transactional
	public int saveCostCenter(List<CostCenterModel> model) throws Exception {
		int result = 0;
		for (CostCenterModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += costCenterMapper.insertCostCenter(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += costCenterMapper.updateCostCenter(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteCostCenter(List<CostCenterModel> model) throws Exception {
		int result = 0;
		for (CostCenterModel dom : model) {
			result += costCenterMapper.deleteCostCenter(dom);
		}
		return result;
	}
}
