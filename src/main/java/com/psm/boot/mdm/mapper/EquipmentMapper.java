package com.psm.boot.mdm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.EquipmentCriteria;
import com.psm.boot.mdm.model.EquipmentLicenseModel;
import com.psm.boot.mdm.model.EquipmentMaterialModel;
import com.psm.boot.mdm.model.EquipmentModel;
import com.psm.boot.mdm.model.EquipmentPsmModel;
import com.psm.boot.mdm.model.EquipmentRankModel;
import com.psm.boot.mdm.model.EquipmentSpecModel;

@DefaultConnMapper
public interface EquipmentMapper {
	List<EquipmentModel> getEquipments(EquipmentCriteria defaultParam) throws Exception;
	EquipmentModel getEquipment(EquipmentCriteria defaultParam) throws Exception;
	int checkEquipment(EquipmentCriteria defaultParam) throws Exception;
	int insertEquipment(EquipmentModel model) throws Exception;
	int updateEquipment(EquipmentModel model) throws Exception;
	int deleteEquipmentDailyItemByEquipmentCd(@Param("equipmentCd") String equipmentCd) throws Exception;
	int deleteEquipmentDeteriorItemByEquipmentCd(@Param("equipmentCd") String equipmentCd) throws Exception;
	int insertEquipmentDailyItem(EquipmentModel model) throws Exception;
	int insertEquipmentDeteriorItem(EquipmentModel model) throws Exception;

	List<EquipmentSpecModel> getEquipmentSpecs(EquipmentCriteria defaultParam) throws Exception;
	int insertEquipmentSpec(EquipmentSpecModel model) throws Exception;
	int updateEquipmentSpec(EquipmentSpecModel model) throws Exception;
	int deleteEquipmentSpec(EquipmentSpecModel model) throws Exception;

	List<EquipmentRankModel> getEquipmentRanks(EquipmentCriteria defaultParam) throws Exception;
	EquipmentRankModel getEquipmentRank(EquipmentCriteria defaultParam) throws Exception;
	int insertEquipmentRank(EquipmentRankModel model) throws Exception;
	int updateEquipmentRank(EquipmentRankModel model) throws Exception;

	List<EquipmentMaterialModel> getEquipmentMaterials(EquipmentCriteria defaultParam) throws Exception;
	int insertEquipmentMaterial(EquipmentMaterialModel model) throws Exception;
	int deleteEquipmentMaterial(EquipmentMaterialModel model) throws Exception;

	List<EquipmentPsmModel> getEquipmentPsm(EquipmentCriteria defaultParam) throws Exception;
	List<EquipmentLicenseModel> getEquipmentLicense(EquipmentCriteria defaultParam) throws Exception;
}
