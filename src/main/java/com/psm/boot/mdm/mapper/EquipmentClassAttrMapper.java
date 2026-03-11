package com.psm.boot.mdm.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.EquipmentClassAttrCriteria;
import com.psm.boot.mdm.controller.EquipmentCriteria;
import com.psm.boot.mdm.model.EquipmentClassAttrDefModel;
import com.psm.boot.mdm.model.EquipmentSpecModel;

import java.util.List;

@DefaultConnMapper
public interface EquipmentClassAttrMapper {

    List<EquipmentClassAttrDefModel> getEquipmentClassAttrs(EquipmentClassAttrCriteria defaultParam) throws Exception;
    List<EquipmentSpecModel> getEquipmentClassNewAttrs(EquipmentCriteria defaultParam) throws Exception;
    void insertEquipmentClassAttrDef(EquipmentClassAttrDefModel model) throws Exception;
    void updateEquipmentClassAttrDef(EquipmentClassAttrDefModel model) throws Exception;

}
