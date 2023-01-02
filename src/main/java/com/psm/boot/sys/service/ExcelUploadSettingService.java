package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.common.controller.UploadCriteria;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.sys.controller.ExcelUploadSettingCriteria;
import com.psm.boot.sys.mapper.ExcelUploadSettingMapper;
import com.psm.boot.sys.model.ExcelUploadSettingModel;

@Service
@Transactional
public class ExcelUploadSettingService {
	@Autowired
	private ExcelUploadSettingMapper excelUploadSettingMapper;
	@Autowired
	private UploadService uploadService;

    public List<ExcelUploadSettingModel> getExcelUploadSettings(ExcelUploadSettingCriteria defaultParam) throws Exception {
		return excelUploadSettingMapper.getExcelUploadSettings(defaultParam);
    }
    
    public ExcelUploadSettingModel getExcelUploadSetting(ExcelUploadSettingCriteria defaultParam, String taskClassCd) throws Exception {
    	defaultParam.setTaskClassCd(taskClassCd);
        return excelUploadSettingMapper.getExcelUploadSetting(defaultParam);
    }

    public int checkTaskClassCd(ExcelUploadSettingCriteria defaultParam, String taskClassCd) throws Exception {
    	defaultParam.setTaskClassCd(taskClassCd);
        return excelUploadSettingMapper.checkTaskClassCd(defaultParam);
    }
    
	public int insertExcelUploadSetting(ExcelUploadSettingModel model) throws Exception {
		return excelUploadSettingMapper.insertExcelUploadSetting(model);
	}
	
	public int updateExcelUploadSetting(ExcelUploadSettingModel model) throws Exception {
		return excelUploadSettingMapper.updateExcelUploadSetting(model);
	}
	
	public byte[] getExcelUploadTemplate(ExcelUploadSettingCriteria defaultParam) throws Exception {
		ExcelUploadSettingModel model = excelUploadSettingMapper.getExcelUploadSetting(defaultParam);
		return uploadService.getFileToByte(new UploadCriteria("EXCEL_UPLOAD_TEMPLATE", model.getTaskClassCd()));
	}
}