package com.psm.boot.mdm.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.EquipmentClassCriteria;
import com.psm.boot.mdm.controller.EquipmentSpecMstCriteria;
import com.psm.boot.mdm.model.EquipmentClassModel;
import com.psm.boot.mdm.model.EquipmentSpecMstModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface EquipmentSpecMstMapper {
    List<EquipmentSpecMstModel> getMstEquipmentSpecMsts(EquipmentSpecMstCriteria defaultParam) throws Exception;
    int insertMstEquipmentSpecMst(EquipmentSpecMstModel equipmentClass) throws Exception;
    int updateMstEquipmentSpecMst(EquipmentSpecMstModel equipmentClass) throws Exception;
    int deleteMstEquipmentSpecMst(@Param("equipmentSpecMasterId") String equipmentSpecMasterId) throws Exception;
}
