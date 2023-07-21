package com.psm.boot.mdm.service;

import com.psm.boot.mdm.controller.EquipmentClassCriteria;
import com.psm.boot.mdm.controller.EquipmentSpecMstCriteria;
import com.psm.boot.mdm.mapper.EquipmentClassMapper;
import com.psm.boot.mdm.mapper.EquipmentSpecMstMapper;
import com.psm.boot.mdm.model.EquipmentClassModel;
import com.psm.boot.mdm.model.EquipmentSpecMstModel;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EquipmentSpecMstService {

    @Autowired
    private EquipmentSpecMstMapper equipmentSpecMstMapper;

    public List<EquipmentSpecMstModel> getMstEquipmentSpecMsts(EquipmentSpecMstCriteria defaultParam) throws Exception {
        return equipmentSpecMstMapper.getMstEquipmentSpecMsts(defaultParam);
    }

    @Transactional
    public int saveMstEquipmentSpecMst(List<EquipmentSpecMstModel> models) throws Exception {
        if (CollectionUtils.isNotEmpty(models)) {
            for (EquipmentSpecMstModel model : models) {
                if ("C".equals(model.getEditFlag())) {
                    equipmentSpecMstMapper.insertMstEquipmentSpecMst(model);
                } else if ("U".equals(model.getEditFlag())) {
                    equipmentSpecMstMapper.updateMstEquipmentSpecMst(model);
                }
            }
        }
        return 1;
    }

}
