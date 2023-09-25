package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.SwsCriteria;
import com.psm.boot.mdm.model.*;
import com.psm.boot.wod.model.WorkOrderPlanEquipModel;
import org.apache.ibatis.annotations.Param;

@DefaultConnMapper
public interface SwsMapper {
	List<SwsModel> getSwss(SwsCriteria defaultParam) throws Exception;
	List<SwsModel> getSwsRevs(SwsCriteria defaultParam) throws Exception;
	SwsModel getSws(SwsCriteria defaultParam) throws Exception;
	int insertSws(SwsModel model) throws Exception;
	int updateSws(SwsModel model) throws Exception;
	int deleteSws(SwsModel model) throws Exception;

	// 설비
	List<SwsEquipmentModel> getSwsEquipments(SwsCriteria defaultParam) throws Exception;
	int insertSwsEquipment(SwsEquipmentModel model) throws Exception;
	int deleteSwsEquipByMain(SwsEquipmentModel model) throws Exception;
	int deleteSwsEquipment(SwsEquipmentModel model) throws Exception;

	// 코스트센터
	List<SwsCostModel> getSwsCosts(SwsCriteria defaultParam) throws Exception;
	int insertSwsCost(SwsCostModel model) throws Exception;
	int updateSwsCost(SwsCostModel model) throws Exception;
	int deleteSwsCost(SwsCostModel model) throws Exception;

	// 작업계획
	List<SwsWorkModel> getSwsWorks(SwsCriteria defaultParam) throws Exception;
	SwsWorkModel getSwsWork(SwsCriteria defaultParam) throws Exception;
	int insertSwsWork(SwsWorkModel model) throws Exception;
	int updateSwsWork(SwsWorkModel model) throws Exception;
	int deleteSwsWork(@Param("mdmSwsWorkId") String mdmSwsWorkId) throws Exception;


	// 자재
	List<SwsMaterialModel> getSwsMaterials(SwsCriteria defaultParam) throws Exception;
	int insertSwsMaterial(SwsMaterialModel model) throws Exception;
	int updateSwsMaterial(SwsMaterialModel model) throws Exception;
	int deleteSwsMaterial(SwsMaterialModel model) throws Exception;
	
	// 서비스
	List<SwsServiceModel> getSwsServices(SwsCriteria defaultParam) throws Exception;
	int insertSwsService(SwsServiceModel model) throws Exception;
	int updateSwsService(SwsServiceModel model) throws Exception;
	int deleteSwsService(SwsServiceModel model) throws Exception;
	
	// 공기구
	List<SwsToolModel> getSwsTools(SwsCriteria defaultParam) throws Exception;
	int insertSwsTool(SwsToolModel model) throws Exception;
	int updateSwsTool(SwsToolModel model) throws Exception;
	int deleteSwsTool(SwsToolModel model) throws Exception;
	
	// 작업자
	List<SwsWorkerModel> getSwsWorkers(SwsCriteria defaultParam) throws Exception;
	int insertSwsWorker(SwsWorkerModel model) throws Exception;
	int updateSwsWorker(SwsWorkerModel model) throws Exception;
	int deleteSwsWorker(SwsWorkerModel model) throws Exception;
}
