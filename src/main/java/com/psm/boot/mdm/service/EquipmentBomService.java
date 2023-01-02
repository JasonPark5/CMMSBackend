package com.psm.boot.mdm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.mdm.controller.EquipmentBomCriteria;
import com.psm.boot.mdm.mapper.EquipmentBomMapper;
import com.psm.boot.mdm.model.EquipmentBomModel;

@Service
public class EquipmentBomService {
	@Autowired
	private EquipmentBomMapper equipmentBomMapper;

    public List<EquipmentBomModel> getEquipmentBoms(EquipmentBomCriteria defaultParam) throws Exception {
		return equipmentBomMapper.getEquipmentBoms(defaultParam);
    }
    public EquipmentBomModel getEquipmentBom(EquipmentBomCriteria defaultParam) throws Exception {
		return equipmentBomMapper.getEquipmentBom(defaultParam);
    }
	@Transactional
	public void insertEquipmentBom(EquipmentBomModel model) throws Exception {
		equipmentBomMapper.insertEquipmentBom(model);
	}	
	@Transactional
	public void updateEquipmentBom(EquipmentBomModel model) throws Exception {
		equipmentBomMapper.updateEquipmentBom(model);
	}	
	@Transactional
	public int deleteEquipmentBom(String equipmentBomCd) throws Exception {
		EquipmentBomModel model = new EquipmentBomModel();
		model.setEquipmentBomCd(equipmentBomCd);
		return equipmentBomMapper.deleteEquipmentBom(model);
	}

}
