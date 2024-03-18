package com.psm.boot.mdm.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.EquipmentSpareHistoryCriteria;
import com.psm.boot.mdm.model.EquipmentBomInModel;
import com.psm.boot.mdm.model.EquipmentBomOutModel;
import com.psm.boot.mdm.model.EquipmentSpareHistoryModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface EquipmentSpareHistoryMapper {
    List<EquipmentSpareHistoryModel> getEquipmentSpareHistories(EquipmentSpareHistoryCriteria defaultParam) throws Exception;
    EquipmentSpareHistoryModel getEquipmentSpareHistory(EquipmentSpareHistoryCriteria defaultParam) throws Exception;

    List<EquipmentBomInModel> getEquipmentBomIns(EquipmentSpareHistoryCriteria defaultParam) throws Exception;
    int insertEquipmentBomIn(EquipmentBomInModel equipmentSpareHistory) throws Exception;
    int updateEquipmentBomIn(EquipmentBomInModel equipmentSpareHistory) throws Exception;
    int deleteEquipmentBomIn(@Param("equipmentInCd") String equipmentInCd) throws Exception;

    List<EquipmentBomOutModel> getEquipmentBomOuts(EquipmentSpareHistoryCriteria defaultParam) throws Exception;
    int insertEquipmentBomOut(EquipmentBomOutModel equipmentSpareHistory) throws Exception;
    int updateEquipmentBomOut(EquipmentBomOutModel equipmentSpareHistory) throws Exception;
    int deleteEquipmentBomOut(@Param("equipmentOutCd") String equipmentOutCd) throws Exception;
}
