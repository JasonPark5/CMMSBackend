package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.EquipmentBomCriteria;
import com.psm.boot.mdm.model.EquipmentBomModel;

@DefaultConnMapper
public interface EquipmentBomMapper {
	List<EquipmentBomModel> getEquipmentBoms(EquipmentBomCriteria defaultParam) throws Exception;
	EquipmentBomModel getEquipmentBom(EquipmentBomCriteria defaultParam) throws Exception;
	int insertEquipmentBom(EquipmentBomModel model) throws Exception;
	int updateEquipmentBom(EquipmentBomModel model) throws Exception;
	int deleteEquipmentBom(EquipmentBomModel model) throws Exception;
}
