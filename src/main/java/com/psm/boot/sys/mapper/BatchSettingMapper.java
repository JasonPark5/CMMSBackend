package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.BatchSettingCriteria;
import com.psm.boot.sys.model.BatchSettingModel;

@DefaultConnMapper
public interface BatchSettingMapper {
	List<BatchSettingModel> getBatchSettings(BatchSettingCriteria defaultParam) throws Exception;
	BatchSettingModel getBatchSetting(BatchSettingCriteria defaultParam) throws Exception;
    int checkBatchClassName(BatchSettingCriteria defaultParam) throws Exception;
	int insertBatchSetting(BatchSettingModel model) throws Exception;
	int updateBatchSetting(BatchSettingModel model) throws Exception;
	int deleteBatchSetting(BatchSettingCriteria defaultParam) throws Exception;
}