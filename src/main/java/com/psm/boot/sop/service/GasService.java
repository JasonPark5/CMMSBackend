package com.psm.boot.sop.service;

import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sop.controller.GasCriteria;
import com.psm.boot.sop.mapper.GasMapper;
import com.psm.boot.sop.model.GasHasWorkTypeModel;
import com.psm.boot.sop.model.GasModel;

@Service
public class GasService {
	@Autowired
	private GasMapper gasMapper;

    public List<GasModel> getGases(GasCriteria defaultParam) throws Exception {
    	List<GasModel> gases = gasMapper.getGases(defaultParam);
    	if (CollectionUtils.isNotEmpty(gases)) {
    		for (GasModel gas : gases) {
    			defaultParam.setSopGasId(gas.getSopGasId());
    			gas.setWorkTypes(gasMapper.getGasHasWorkTypes(defaultParam));
    		}
    	}
		return gases;
    }

	@Transactional
	public int saveGas(List<GasModel> gasModels) throws Exception {
		if (CollectionUtils.isNotEmpty(gasModels)) {
			for (GasModel gas : gasModels) {
				if ("U".equals(gas.getEditFlag())) {
					// 가스 수정
					gasMapper.updateGas(gas);
					
					this.saveGasHasWorkType(gas);
				} else if ("C".equals(gas.getEditFlag())) {
					// 가스 등록
					gasMapper.insertGas(gas);
					
					this.saveGasHasWorkType(gas);
				}
			}
		}
		return 1;
	}
	
	public int saveGasHasWorkType(GasModel gas) throws Exception {
		gasMapper.deleteGasHasWorkType(gas.getSopGasId());
		if (CollectionUtils.isNotEmpty(gas.getWorkTypes())) {
			for (GasHasWorkTypeModel workTpye : gas.getWorkTypes()) {
				workTpye.setSopGasId(gas.getSopGasId());
				gasMapper.insertGasHasWorkType(workTpye);
			}
		}
		return 1;
	}

}
