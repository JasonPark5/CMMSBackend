package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.mdm.model.*;
import com.psm.boot.wod.model.WorkOrderResultBreakdownCodeModel;
import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.EquipmentCriteria;

@DefaultConnMapper
public interface EquipmentMapper {
	List<EquipmentModel> getEquipments(EquipmentCriteria defaultParam) throws Exception;
	List<EquipmentModel> getEquipmentRevs(EquipmentCriteria defaultParam) throws Exception;
	List<EquipmentModel> getEquipmentOperationRevs(EquipmentCriteria defaultParam) throws Exception;
	EquipmentModel getEquipmentOperation(EquipmentCriteria defaultParam) throws Exception;
	EquipmentModel getEquipment(EquipmentCriteria defaultParam) throws Exception;
	int checkEquipment(EquipmentCriteria defaultParam) throws Exception;
	int insertEquipment(EquipmentModel model) throws Exception;
	int updateEquipment(EquipmentModel model) throws Exception;
	int updateEquipmentRevOperTime(EquipmentOperTimeModel model) throws Exception;
	int updateEquipmentMstOperation(EquipmentModel model) throws Exception;
	int deleteEquipmentDailyItemByEquipmentCd(@Param("equipmentCd") String equipmentCd) throws Exception;
	int deleteEquipmentDeteriorItemByEquipmentCd(@Param("equipmentCd") String equipmentCd) throws Exception;
	int insertEquipmentDailyItem(EquipmentModel model) throws Exception;
	int insertEquipmentDeteriorItem(EquipmentModel model) throws Exception;

	EquipmentBreakdownModel getPrevBreakdownDate(EquipmentCriteria defaultParam) throws Exception;
	List<EquipmentBreakdownModel> getEquipmentBreakdowns(EquipmentCriteria defaultParam) throws Exception;
	List<EquipmentBreakdownCodeModel> getEquipmentBreakdownCodes(@Param("equipmentBreakdownId") String equipmentBreakdownId,
																 @Param("workResultBreakdownId") String workResultBreakdownId,
																 @Param("breakdownResultTypeCd") String breakdownResultTypeCd,
																 @Param("isUpdate") String isUpdate) throws Exception;
	int insertEquipmentBreakdown(EquipmentBreakdownModel model) throws Exception;
	int updateEquipmentBreakdown(EquipmentBreakdownModel model) throws Exception;
	int updateEquipmentBreakdownMttf(EquipmentBreakdownModel model) throws Exception;
	int deleteEquipmentBreakdown(EquipmentBreakdownModel model) throws Exception;
	int deleteEquipmentBreakdownCode(EquipmentBreakdownModel model) throws Exception;
	int insertEquipmentBreakdownCode(EquipmentBreakdownCodeModel model) throws Exception;

	List<EquipmentOperationModel> getEquipmentOperations(EquipmentCriteria defaultParam) throws Exception;
	int insertEquipmentOperation(EquipmentOperationModel model) throws Exception;
	int updateEquipmentOperation(EquipmentOperationModel model) throws Exception;
	int deleteEquipmentOperation(EquipmentOperationModel model) throws Exception;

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

	EquipmentModel getEquipmentManageLog(EquipmentCriteria defaultParam) throws Exception;
	List<EquipmentManageLogModel> getEquipmentManageLogs(EquipmentCriteria defaultParam) throws Exception;

	void updateEquipmentStatus(EquipmentModel model) throws Exception;
	void updateEquipmentOperationBatch() throws Exception;
}
