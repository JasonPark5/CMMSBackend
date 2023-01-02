package com.psm.boot.mdm.service;

import java.util.List;

import com.psm.boot.mdm.controller.EquipmentClassCriteria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.mdm.mapper.EquipmentClassMapper;
import com.psm.boot.mdm.model.EquipmentClassModel;

@Service
public class EquipmentClassService {

    @Autowired
    private EquipmentClassMapper equipmentClassMapper;

    public List<EquipmentClassModel> getEquipmentClasses(EquipmentClassCriteria defaultParam) throws Exception {
        return equipmentClassMapper.getEquipmentClasses(defaultParam);
    }

    public EquipmentClassModel getEquipmentClass(EquipmentClassCriteria defaultParam, String equipmentTypeCd, String plantCd) throws Exception {
        defaultParam.setEquipmentTypeCd(equipmentTypeCd);
        defaultParam.setPlantCd(plantCd);
        return equipmentClassMapper.getEquipmentClass(defaultParam);
    }
    public int checkEquipmentClass(EquipmentClassCriteria defaultParam, String equipmentTypeCd, String plantCd) throws Exception {
        defaultParam.setEquipmentTypeCd(equipmentTypeCd);
        defaultParam.setPlantCd(plantCd);
        return equipmentClassMapper.checkEquipmentClass(defaultParam);
    }

    public EquipmentClassModel insertEquipmentClass(EquipmentClassModel equipmentClass) throws Exception {
        equipmentClassMapper.insertEquipmentClass(equipmentClass);
        return equipmentClass;
    }

    public EquipmentClassModel updateEquipmentClass(EquipmentClassModel equipmentClass) throws Exception {
        equipmentClassMapper.updateEquipmentClass(equipmentClass);
        return equipmentClass;
    }
}
