package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.ExcelUploadSettingCriteria;
import com.psm.boot.sys.model.ExcelUploadSettingModel;

@DefaultConnMapper
public interface ExcelUploadSettingMapper {
	List<ExcelUploadSettingModel> getExcelUploadSettings(ExcelUploadSettingCriteria defaultParam) throws Exception;
	ExcelUploadSettingModel getExcelUploadSetting(ExcelUploadSettingCriteria defaultParam) throws Exception;
    int checkTaskClassCd(ExcelUploadSettingCriteria defaultParam) throws Exception;
	int insertExcelUploadSetting(ExcelUploadSettingModel model) throws Exception;
	int updateExcelUploadSetting(ExcelUploadSettingModel model) throws Exception;
}