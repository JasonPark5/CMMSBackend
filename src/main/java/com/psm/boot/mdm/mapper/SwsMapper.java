package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.SwsCriteria;
import com.psm.boot.mdm.model.SwsEquipmentModel;
import com.psm.boot.mdm.model.SwsLocationModel;
import com.psm.boot.mdm.model.SwsMaterialModel;
import com.psm.boot.mdm.model.SwsModel;
import com.psm.boot.mdm.model.SwsServiceModel;
import com.psm.boot.mdm.model.SwsStepModel;
import com.psm.boot.mdm.model.SwsToolModel;
import com.psm.boot.mdm.model.SwsWorkerModel;

@DefaultConnMapper
public interface SwsMapper {
	List<SwsModel> getSwss(SwsCriteria defaultParam) throws Exception;
	List<SwsModel> getSwsRevs(SwsCriteria defaultParam) throws Exception;
	SwsModel getSws(SwsCriteria defaultParam) throws Exception;
	int insertSws(SwsModel model) throws Exception;
	int updateSws(SwsModel model) throws Exception;
	int deleteSws(SwsModel model) throws Exception;

	List<SwsStepModel> getSwsSteps(SwsCriteria defaultParam) throws Exception;
	int insertSwsStep(SwsStepModel model) throws Exception;
	int updateSwsStep(SwsStepModel model) throws Exception;
	int deleteSwsStep(SwsStepModel model) throws Exception;

	List<SwsEquipmentModel> getSwsEquipments(SwsCriteria defaultParam) throws Exception;
	int insertSwsEquipment(SwsEquipmentModel model) throws Exception;
	int deleteSwsEquipment(SwsEquipmentModel model) throws Exception;

	List<SwsLocationModel> getSwsLocations(SwsCriteria defaultParam) throws Exception;
	int insertSwsLocation(SwsLocationModel model) throws Exception;
	int deleteSwsLocation(SwsLocationModel model) throws Exception;

	List<SwsMaterialModel> getSwsMaterials(SwsCriteria defaultParam) throws Exception;
	int insertSwsMaterial(SwsMaterialModel model) throws Exception;
	int updateSwsMaterial(SwsMaterialModel model) throws Exception;
	int deleteSwsMaterial(SwsMaterialModel model) throws Exception;

	List<SwsServiceModel> getSwsServices(SwsCriteria defaultParam) throws Exception;
	int insertSwsService(SwsServiceModel model) throws Exception;
	int updateSwsService(SwsServiceModel model) throws Exception;
	int deleteSwsService(SwsServiceModel model) throws Exception;

	List<SwsToolModel> getSwsTools(SwsCriteria defaultParam) throws Exception;
	int insertSwsTool(SwsToolModel model) throws Exception;
	int updateSwsTool(SwsToolModel model) throws Exception;
	int deleteSwsTool(SwsToolModel model) throws Exception;

	List<SwsWorkerModel> getSwsWorkers(SwsCriteria defaultParam) throws Exception;
	int insertSwsWorker(SwsWorkerModel model) throws Exception;
	int updateSwsWorker(SwsWorkerModel model) throws Exception;
	int deleteSwsWorker(SwsWorkerModel model) throws Exception;
}
