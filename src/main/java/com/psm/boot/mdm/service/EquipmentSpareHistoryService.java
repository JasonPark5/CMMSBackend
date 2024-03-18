package com.psm.boot.mdm.service;

import com.psm.boot.mdm.controller.EquipmentSpareHistoryCriteria;
import com.psm.boot.mdm.mapper.EquipmentSpareHistoryMapper;
import com.psm.boot.mdm.model.EquipmentBomInModel;
import com.psm.boot.mdm.model.EquipmentBomOutModel;
import com.psm.boot.mdm.model.EquipmentSpareHistoryModel;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EquipmentSpareHistoryService {

    @Autowired
    private EquipmentSpareHistoryMapper equipmentSpareHistoryMapper;

    public List<EquipmentSpareHistoryModel> getEquipmentSpareHistories(EquipmentSpareHistoryCriteria defaultParam) throws Exception {
        return equipmentSpareHistoryMapper.getEquipmentSpareHistories(defaultParam);
    }

    public EquipmentSpareHistoryModel getEquipmentSpareHistory(EquipmentSpareHistoryCriteria defaultParam, String equipmentBomCd) throws Exception {
        defaultParam.setEquipmentBomCd(equipmentBomCd);
        EquipmentSpareHistoryModel model = equipmentSpareHistoryMapper.getEquipmentSpareHistory(defaultParam);
        model.setEquipInList(equipmentSpareHistoryMapper.getEquipmentBomIns(defaultParam));
        model.setEquipOutList(equipmentSpareHistoryMapper.getEquipmentBomOuts(defaultParam));
        return model;
    }

    @Transactional
    public int saveEquipmentBomIn(List<EquipmentBomInModel> models) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(models)) {
            for (EquipmentBomInModel bomInModel : models) {
                if ("C".equals(bomInModel.getEditFlag())) {
                    result += equipmentSpareHistoryMapper.insertEquipmentBomIn(bomInModel);
                } else if("U".equals(bomInModel.getEditFlag())) {
                    result += equipmentSpareHistoryMapper.updateEquipmentBomIn(bomInModel);
                }
            }
        }
        return result;
    }
    @Transactional
    public int deleteEquipmentBomIn(List<EquipmentBomInModel> models) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(models)) {
            for (EquipmentBomInModel bomInModel : models) {
                result += equipmentSpareHistoryMapper.deleteEquipmentBomIn(bomInModel.getEquipmentInCd());
            }
        }
        return result;
    }

    @Transactional
    public int saveEquipmentBomOut(List<EquipmentBomOutModel> models) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(models)) {
            for (EquipmentBomOutModel bomOutModel : models) {
                if ("C".equals(bomOutModel.getEditFlag())) {
                    result += equipmentSpareHistoryMapper.insertEquipmentBomOut(bomOutModel);
                } else if("U".equals(bomOutModel.getEditFlag())) {
                    result += equipmentSpareHistoryMapper.updateEquipmentBomOut(bomOutModel);
                }
            }
        }
        return result;
    }
    @Transactional
    public int deleteEquipmentBomOut(List<EquipmentBomOutModel> models) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(models)) {
            for (EquipmentBomOutModel bomOutModel : models) {
                result += equipmentSpareHistoryMapper.deleteEquipmentBomOut(bomOutModel.getEquipmentOutCd());
            }
        }
        return result;
    }
}
