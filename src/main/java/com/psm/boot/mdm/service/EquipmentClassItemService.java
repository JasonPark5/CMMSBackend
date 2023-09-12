package com.psm.boot.mdm.service;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.mdm.controller.EquipmentClassInsItemCriteria;
import com.psm.boot.mdm.controller.EquipmentClassItemCriteria;
import com.psm.boot.mdm.mapper.EquipmentClassItemMapper;
import com.psm.boot.mdm.model.EquipmentClassInsItemModel;
import com.psm.boot.mdm.model.EquipmentClassItemModel;
import com.psm.boot.min.model.EquipmentDailyItemModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EquipmentClassItemService {

    @Autowired
    private EquipmentClassItemMapper equipmentClassItemMapper;
    
    public List<EquipmentDailyItemModel> getEquipmentDailyItems(EquipmentClassItemCriteria defaultParam, String equipmentTypeCd, String plantCd) throws Exception {
        defaultParam.setEquipmentTypeCd(equipmentTypeCd);
        defaultParam.setPlantCd(plantCd);
        return equipmentClassItemMapper.getEquipmentDailyItems(defaultParam);
    }

    @Transactional
    public EquipmentDailyItemModel saveEquipmentDailyItem(List<EquipmentDailyItemModel> equipmentClassItems) throws Exception {
        if (equipmentClassItems != null && equipmentClassItems.size() > 0) {
            for(EquipmentDailyItemModel equipmentClassItem : equipmentClassItems) {
                if ("C".equals(equipmentClassItem.getEditFlag())) {
                    equipmentClassItemMapper.insertEquipmentDailyItem(equipmentClassItem);
                } else if ("U".equals(equipmentClassItem.getEditFlag())){
                    equipmentClassItemMapper.updateEquipmentDailyItem(equipmentClassItem);
                }
            }
        }
        return equipmentClassItems.get(0);
    }

    @Transactional
    public int deleteEquipmentDailyItem(List<EquipmentDailyItemModel> equipmentClassItems) throws Exception {
        int result = 0;
        for (EquipmentDailyItemModel equipmentClassItem : equipmentClassItems) {
            result += equipmentClassItemMapper.deleteEquipmentDailyItem(equipmentClassItem.getCheckTypeItemId());
        }
        return result;
    }
    
    public List<EquipmentDailyItemModel> getEquipmentByItems(EquipmentClassItemCriteria defaultParam) throws Exception {
        return equipmentClassItemMapper.getEquipmentByItems(defaultParam);
    }

    @Transactional
    public EquipmentDailyItemModel saveEquipmentByItem(List<EquipmentDailyItemModel> equipmentClassItems) throws Exception {
        if (equipmentClassItems != null && equipmentClassItems.size() > 0) {
            for(EquipmentDailyItemModel equipmentClassItem : equipmentClassItems) {
                if ("C".equals(equipmentClassItem.getEditFlag())) {
                    equipmentClassItemMapper.insertEquipmentByItem(equipmentClassItem);
                } else if ("U".equals(equipmentClassItem.getEditFlag())){
                    equipmentClassItemMapper.updateEquipmentByItem(equipmentClassItem);
                }
            }
        }
        return equipmentClassItems.get(0);
    }

    @Transactional
    public int deleteEquipmentByItem(List<EquipmentDailyItemModel> equipmentClassItems) throws Exception {
        int result = 0;
        for (EquipmentDailyItemModel equipmentClassItem : equipmentClassItems) {
            result += equipmentClassItemMapper.deleteEquipmentByItem(equipmentClassItem.getCheckItemId());
        }
        return result;
    }

    public List<EquipmentClassItemModel> getEquipmentClassItems(EquipmentClassItemCriteria defaultParam) throws Exception {
        return equipmentClassItemMapper.getEquipmentClassItems(defaultParam);
    }

	@Transactional
    public EquipmentClassItemModel saveEquipmentClassItem(List<EquipmentClassItemModel> equipmentClassItems) throws Exception {
        if (equipmentClassItems != null && equipmentClassItems.size() > 0) {
            for(EquipmentClassItemModel equipmentClassItem : equipmentClassItems) {
                if (equipmentClassItem.getEditFlag() != null && equipmentClassItem.getEditFlag().equals("C")) {
                    equipmentClassItemMapper.insertEquipmentClassItem(equipmentClassItem);
                } else {
                    equipmentClassItemMapper.updateEquipmentClassItem(equipmentClassItem);
                }
            }
        }
        return equipmentClassItems.get(0);
    }

	@Transactional
    public int deleteEquipmentClassItem(List<EquipmentClassItemModel> equipmentClassItems) throws Exception {
        int result = 0;
        for (EquipmentClassItemModel equipmentClassItem : equipmentClassItems) {
            result += equipmentClassItemMapper.deleteEquipmentClassItem(equipmentClassItem);
        }
        return result;
    }

    public List<EquipmentClassInsItemModel> getEquipmentDeteriorItems(EquipmentClassItemCriteria defaultParam, String equipmentTypeCd, String plantCd) throws Exception {
        defaultParam.setEquipmentTypeCd(equipmentTypeCd);
        defaultParam.setPlantCd(plantCd);
        return equipmentClassItemMapper.getEquipmentDeteriorItems(defaultParam);
    }

	@Transactional
    public EquipmentClassInsItemModel saveEquipmentDeteriorItem(List<EquipmentClassInsItemModel> equipmentClassItems) throws Exception {
       if (equipmentClassItems != null && equipmentClassItems.size() > 0) {
           for(EquipmentClassInsItemModel equipmentClassItem : equipmentClassItems) {
               if ("C".equals(equipmentClassItem.getEditFlag())) {
                   equipmentClassItemMapper.insertEquipmentDeteriorItem(equipmentClassItem);
               } else if ("U".equals(equipmentClassItem.getEditFlag())){
                   equipmentClassItemMapper.updateEquipmentDeteriorItem(equipmentClassItem);
               }
           }
       }
       return equipmentClassItems.get(0);
   }

    @Transactional
     public int deleteEquipmentDeteriorItem(List<EquipmentClassInsItemModel> equipmentClassItems) throws Exception {
         int result = 0;
         for (EquipmentClassInsItemModel equipmentClassItem : equipmentClassItems) {
             result += equipmentClassItemMapper.deleteEquipmentDeteriorItem(equipmentClassItem.getCheckItemId());
         }
         return result;
     }

}
