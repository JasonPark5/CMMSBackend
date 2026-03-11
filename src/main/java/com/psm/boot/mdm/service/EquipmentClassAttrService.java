package com.psm.boot.mdm.service;

import com.psm.boot.mdm.controller.EquipmentClassAttrCriteria;
import com.psm.boot.mdm.mapper.EquipmentClassAttrMapper;
import com.psm.boot.mdm.model.EquipmentClassAttrDefModel;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentClassAttrService {

    @Autowired
    private EquipmentClassAttrMapper equipmentClassAttrMapper;

    public List<EquipmentClassAttrDefModel> getEquipmentClassAttrs(EquipmentClassAttrCriteria defaultParam) throws Exception{
        return equipmentClassAttrMapper.getEquipmentClassAttrs(defaultParam);
    }

    public int saveEquipmentClassAttrs(List<EquipmentClassAttrDefModel> models) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(models)) {
            for (EquipmentClassAttrDefModel model : models) {
                if ("C".equals(model.getEditFlag())) {
                    equipmentClassAttrMapper.insertEquipmentClassAttrDef(model);
                    result += 1;
                } else if ("U".equals(model.getEditFlag())) {
                    equipmentClassAttrMapper.updateEquipmentClassAttrDef(model);
                    result += 1;
                }
            }
        }
        return result;
    }
}
