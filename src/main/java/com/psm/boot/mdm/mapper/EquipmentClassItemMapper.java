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

    List<EquipmentDailyItemModel> getEquipmentByDailyItems(EquipmentClassItemCriteria defaultParam) throws Exception;
    int insertEquipmentByDailyItem(EquipmentDailyItemModel equipmentClassItem) throws Exception;
    int updateEquipmentByDailyItem(EquipmentDailyItemModel equipmentClassItem) throws Exception;
    int deleteEquipmentByDailyItem(@Param("checkItemId") String checkItemId) throws Exception;

    List<EquipmentClassItemModel> getEquipmentClassItems(EquipmentClassItemCriteria defaultParam) throws Exception;
    int insertEquipmentClassItem(EquipmentClassItemModel equipmentClassItem) throws Exception;
    int updateEquipmentClassItem(EquipmentClassItemModel equipmentClassItem) throws Exception;
    int deleteEquipmentClassItem(@Param("equipmentTypeCd") String equipmentTypeCd, @Param("plantCd") String plantCd, @Param("sortOrder") String sortOrder) throws Exception;

    List<EquipmentClassInsItemModel> getEquipmentClassInsItems(EquipmentClassInsItemCriteria defaultParam) throws Exception;
    int getEquipmentClassInsItemsExist(EquipmentClassInsItemModel equipmentClassInsItem) throws Exception;
    int insertEquipmentClassInsItem(EquipmentClassInsItemModel equipmentClassInsItem) throws Exception;
    int updateEquipmentClassInsItem(EquipmentClassInsItemModel equipmentClassInsItem) throws Exception;

    int deleteEquipmentClassInsItem(@Param("equipmentTypeCd") String equipmentTypeCd,
                                     @Param("plantCd") String plantCd,
                                     @Param("checkItemNo") String checkItemNo,
                                     @Param("equipmentCheckTypeCd") String equipmentCheckTypeCd);

    List<EquipmentClassInsItemModel> getEquipmentClassInfoItems(EquipmentClassItemCriteria defaultParam) throws Exception;

    int insertEquipmentClassInfoItem(EquipmentClassInsItemModel equipmentClassInsItem) throws Exception;
    int updateEquipmentClassInfoItem(EquipmentClassInsItemModel equipmentClassInsItem) throws Exception;
    int deleteEquipmentClassInfoItem(@Param("equipmentTypeCd") String equipmentTypeCd,
                                     @Param("plantCd") String plantCd,
                                     @Param("checkItemNo") String checkItemNo,
                                     @Param("equipmentCheckTypeCd") String equipmentCheckTypeCd,
                                     @Param("checkMethodCd") String checkMethodCd);
    int deleteEquipmentClassInfoItemAll(@Param("equipmentTypeCd") String equipmentTypeCd,
						            @Param("plantCd") String plantCd);
}

