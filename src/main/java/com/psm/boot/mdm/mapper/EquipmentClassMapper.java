package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.EquipmentClassCriteria;
import com.psm.boot.mdm.model.EquipmentClassModel;

@DefaultConnMapper
public interface EquipmentClassMapper {
    List<EquipmentClassModel> getEquipmentClasses(EquipmentClassCriteria defaultParam) throws Exception;
    EquipmentClassModel getEquipmentClass(EquipmentClassCriteria defaultParam) throws Exception;
    int checkEquipmentClass(EquipmentClassCriteria defaultParam) throws Exception;
    int insertEquipmentClass(EquipmentClassModel equipmentClass) throws Exception;
    int updateEquipmentClass(EquipmentClassModel equipmentClass) throws Exception;
}
