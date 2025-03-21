package com.psm.boot.sp.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sp.controller.MaterialCriteria;
import com.psm.boot.sp.model.MaterialConductItemModel;
import com.psm.boot.sp.model.MaterialConductModel;
import com.psm.boot.sp.model.MaterialInModel;
import com.psm.boot.sp.model.MaterialInOutMode;
import com.psm.boot.sp.model.MaterialModel;
import com.psm.boot.sp.model.MaterialOutModel;
import com.psm.boot.mdm.model.EquipmentModel;

@DefaultConnMapper
public interface MaterialMapper {
	List<MaterialModel> getMaterials(MaterialCriteria defaultParam) throws Exception;
	MaterialModel getMaterial(MaterialCriteria defaultParam) throws Exception;
	int insertMaterial(MaterialModel model) throws Exception;
	int updateMaterial(MaterialModel model) throws Exception;
	int updateMaterialStock(@Param("materialCd") String materialCd) throws Exception;
	int deleteMaterial(MaterialModel model) throws Exception;

	List<MaterialInModel> getMaterialIns(MaterialCriteria defaultParam) throws Exception;
	int insertMaterialIn(MaterialInModel model) throws Exception;
	int updateMaterialIn(MaterialInModel model) throws Exception;
	int deleteMaterialIn(MaterialInModel model) throws Exception;

	List<MaterialOutModel> getMaterialOutsStatus(MaterialCriteria defaultParam) throws Exception;
	List<MaterialOutModel> getMaterialOuts(MaterialCriteria defaultParam) throws Exception;
	List<MaterialOutModel> getMaterialOutsInput(MaterialCriteria defaultParam) throws Exception;
	List<MaterialOutModel> getMaterialOutTargets(@Param("workPlanId") String workPlanId) throws Exception;
	int insertMaterialOut(MaterialOutModel model) throws Exception;
	int updateMaterialOut(MaterialOutModel model) throws Exception;
	int deleteMaterialOut(MaterialOutModel model) throws Exception;

	List<MaterialConductModel> getMaterialConducts(MaterialCriteria defaultParam) throws Exception;
	MaterialConductModel getMaterialConduct(MaterialCriteria defaultParam) throws Exception;
	int insertMaterialConduct(MaterialConductModel model) throws Exception;
	int updateMaterialConduct(MaterialConductModel model) throws Exception;
	int deleteMaterialConduct(@Param("conductId") String conductId) throws Exception;

	List<MaterialConductItemModel> getMaterialConductItems(MaterialCriteria defaultParam) throws Exception;
	int insertMaterialConductItem(MaterialConductItemModel model) throws Exception;
	int updateMaterialConductItem(MaterialConductItemModel model) throws Exception;
	int deleteMaterialConductItem(MaterialConductItemModel model) throws Exception;
	
	List<MaterialConductItemModel> getMaterialConductItemsHis(MaterialCriteria defaultParam) throws Exception;

	List<MaterialInOutMode> getMaterialInOuts(MaterialCriteria defaultParam) throws Exception;
	// 자재 관련설비
	int insertMaterialEquipment(EquipmentModel model) throws Exception;
	int deleteMaterialEquipment(EquipmentModel model) throws Exception;
	List<EquipmentModel> getMaterialEquipments(MaterialCriteria defaultParam) throws Exception;
}
