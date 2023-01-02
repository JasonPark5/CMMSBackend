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
    
    public List<EquipmentDailyItemModel> getEquipmentByDailyItems(EquipmentClassItemCriteria defaultParam) throws Exception {
        return equipmentClassItemMapper.getEquipmentByDailyItems(defaultParam);
    }

    @Transactional
    public EquipmentDailyItemModel saveEquipmentByDailyItem(List<EquipmentDailyItemModel> equipmentClassItems) throws Exception {
        if (equipmentClassItems != null && equipmentClassItems.size() > 0) {
            for(EquipmentDailyItemModel equipmentClassItem : equipmentClassItems) {
                if ("C".equals(equipmentClassItem.getEditFlag())) {
                    equipmentClassItemMapper.insertEquipmentByDailyItem(equipmentClassItem);
                } else if ("U".equals(equipmentClassItem.getEditFlag())){
                    equipmentClassItemMapper.updateEquipmentByDailyItem(equipmentClassItem);
                }
            }
        }
        return equipmentClassItems.get(0);
    }

    @Transactional
    public int deleteEquipmentByDailyItem(List<EquipmentDailyItemModel> equipmentClassItems) throws Exception {
        int result = 0;
        for (EquipmentDailyItemModel equipmentClassItem : equipmentClassItems) {
            result += equipmentClassItemMapper.deleteEquipmentByDailyItem(equipmentClassItem.getCheckItemId());
        }
        return result;
    }

    public List<EquipmentClassItemModel> getEquipmentClassItems(EquipmentClassItemCriteria defaultParam, String equipmentTypeCd, String plantCd) throws Exception {
        defaultParam.setEquipmentTypeCd(equipmentTypeCd);
        defaultParam.setPlantCd(plantCd);
        return equipmentClassItemMapper.getEquipmentClassItems(defaultParam);
    }

	@Transactional
    public EquipmentClassItemModel insertEquipmentClassItem(List<EquipmentClassItemModel> equipmentClassItems) throws Exception {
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
            result += equipmentClassItemMapper.deleteEquipmentClassItem(equipmentClassItem.getEquipmentTypeCd(), equipmentClassItem.getPlantCd(), equipmentClassItem.getSortOrder());
        }
        return result;
    }

    public List<EquipmentClassInsItemModel> getEquipmentClassInsItems(EquipmentClassInsItemCriteria defaultParam, String equipmentTypeCd, String plantCd) throws Exception {
        defaultParam.setEquipmentTypeCd(equipmentTypeCd);
        defaultParam.setPlantCd(plantCd);
        return equipmentClassItemMapper.getEquipmentClassInsItems(defaultParam);
    }

	@Transactional
    public EquipmentClassInsItemModel insertEquipmentClassInsItem(List<EquipmentClassInsItemModel> equipmentClassInsItems) throws Exception {
        if (equipmentClassInsItems != null && equipmentClassInsItems.size() > 0) {
            for(EquipmentClassInsItemModel equipmentClassInsItem : equipmentClassInsItems) {
                if (equipmentClassInsItem.getEditFlag() != null && equipmentClassInsItem.getEditFlag().equals("C")) {
                	if (equipmentClassItemMapper.getEquipmentClassInsItemsExist(equipmentClassInsItem) < 1) {
                        equipmentClassItemMapper.insertEquipmentClassInsItem(equipmentClassInsItem);
                	}
                } else {
                    equipmentClassItemMapper.updateEquipmentClassInsItem(equipmentClassInsItem);
                }
            }
            insertEquipmentClassInfoItem(equipmentClassInsItems);
        }
        return equipmentClassInsItems.get(0);
    }

	@Transactional
    public int deleteEquipmentClassInsItem(List<EquipmentClassInsItemModel> equipmentClassInsItems) throws Exception {
        int result = 0;
        for (EquipmentClassInsItemModel equipmentClassInsItem : equipmentClassInsItems) {
        	String[] rowkeys = equipmentClassInsItem.getRowkey().split("-");
            // 점검항목 제거
            equipmentClassItemMapper.deleteEquipmentClassInsItem(equipmentClassInsItem.getEquipmentTypeCd(),
                    equipmentClassInsItem.getPlantCd(), equipmentClassInsItem.getCheckItemNo(),
                    equipmentClassInsItem.getEquipmentCheckTypeCd());
        	if (!StringUtil.isEmpty(rowkeys[1])) {
                // 세부항목 제거
                equipmentClassItemMapper.deleteEquipmentClassInfoItem(equipmentClassInsItem.getEquipmentTypeCd(),
                        equipmentClassInsItem.getPlantCd(), equipmentClassInsItem.getCheckItemNo(),
                        equipmentClassInsItem.getEquipmentCheckTypeCd(), equipmentClassInsItem.getCheckMethodCd());
        	}
        }
        return result;
    }


    public List<EquipmentClassInsItemModel> getEquipmentClassInfoItems(EquipmentClassItemCriteria defaultParam) throws Exception {
        return equipmentClassItemMapper.getEquipmentClassInfoItems(defaultParam);
    }

	@Transactional
    public EquipmentClassInsItemModel insertEquipmentClassInfoItem(List<EquipmentClassInsItemModel> equipmentClassInsItems) throws Exception {
        if (equipmentClassInsItems != null && equipmentClassInsItems.size() > 0) {
            equipmentClassItemMapper.deleteEquipmentClassInfoItemAll(equipmentClassInsItems.get(0).getEquipmentTypeCd(), equipmentClassInsItems.get(0).getPlantCd());
            for(EquipmentClassInsItemModel equipmentClassInsItem : equipmentClassInsItems) {
            	if (!StringUtil.isEmpty(equipmentClassInsItem.getCheckMethodCd())) {
                    equipmentClassItemMapper.insertEquipmentClassInfoItem(equipmentClassInsItem);
            	}
            }
        }
        return equipmentClassInsItems.get(0);
    }

//    equipmentTypeCd, plantCd, checkItemNo, equipmentCheckTypeCd
	@Transactional
    public int deleteEquipmentClassInfoItem(List<EquipmentClassInsItemModel> equipmentClassInsItems) throws Exception {
        int result = 0;
        for (EquipmentClassInsItemModel equipmentClassInsItem : equipmentClassInsItems) {
            if (equipmentClassInsItem.getEditFlag() == null || !equipmentClassInsItem.getEditFlag().equals("C")) {
                equipmentClassItemMapper.deleteEquipmentClassInfoItem(equipmentClassInsItem.getEquipmentTypeCd(),
                    equipmentClassInsItem.getPlantCd(), equipmentClassInsItem.getCheckItemNo(),
                    equipmentClassInsItem.getEquipmentCheckTypeCd(), equipmentClassInsItem.getCheckMethodCd());
            }
        }
        return result;
    }
}
