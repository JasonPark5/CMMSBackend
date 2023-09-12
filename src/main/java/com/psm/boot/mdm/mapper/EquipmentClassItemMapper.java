package com.psm.boot.mdm.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.EquipmentClassInsItemCriteria;
import com.psm.boot.mdm.controller.EquipmentClassItemCriteria;
import com.psm.boot.mdm.model.EquipmentClassInsItemModel;
import com.psm.boot.mdm.model.EquipmentClassItemModel;
import com.psm.boot.min.model.EquipmentDailyItemModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface EquipmentClassItemMapper {

    List<EquipmentDailyItemModel> getEquipmentDailyItems(EquipmentClassItemCriteria defaultParam) throws Exception;
    int insertEquipmentDailyItem(EquipmentDailyItemModel equipmentClassItem) throws Exception;
    int updateEquipmentDailyItem(EquipmentDailyItemModel equipmentClassItem) throws Exception;
    int deleteEquipmentDailyItem(@Param("checkTypeItemId") String checkTypeItemId) throws Exception;

    List<EquipmentDailyItemModel> getEquipmentByItems(EquipmentClassItemCriteria defaultParam) throws Exception;
    int insertEquipmentByItem(EquipmentDailyItemModel equipmentClassItem) throws Exception;
    int updateEquipmentByItem(EquipmentDailyItemModel equipmentClassItem) throws Exception;
    int deleteEquipmentByItem(@Param("checkItemId") String checkItemId) throws Exception;

    List<EquipmentClassItemModel> getEquipmentClassItems(EquipmentClassItemCriteria defaultParam) throws Exception;
    int insertEquipmentClassItem(EquipmentClassItemModel equipmentClassItem) throws Exception;
    int updateEquipmentClassItem(EquipmentClassItemModel equipmentClassItem) throws Exception;
    int deleteEquipmentClassItem(EquipmentClassItemModel equipmentClassItem) throws Exception;

    List<EquipmentClassInsItemModel> getEquipmentDeteriorItems(EquipmentClassItemCriteria defaultParam) throws Exception;
    int insertEquipmentDeteriorItem(EquipmentClassInsItemModel equipmentClassInsItem) throws Exception;
    int updateEquipmentDeteriorItem(EquipmentClassInsItemModel equipmentClassInsItem) throws Exception;
    int deleteEquipmentDeteriorItem(@Param("checkItemId") String checkItemId) throws Exception;

}

