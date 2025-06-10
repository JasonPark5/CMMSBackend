package com.psm.boot.sys.service;

import java.io.InputStream;
import java.util.Base64;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.utils.AES256Util;
import com.psm.boot.common.controller.UploadCriteria;
import com.psm.boot.common.model.UploadEncryptModel;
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

	public int checkFileName(ExcelUploadSettingModel model) throws Exception {
		return excelUploadSettingMapper.checkFileName(model);
	}

	public int insertExcelUpload(ExcelUploadSettingModel model) throws Exception {
		return excelUploadSettingMapper.insertExcelUpload(model);
	}

	public String insertExcelUploadSetting(ExcelUploadSettingModel model) throws Exception {
		excelUploadSettingMapper.insertExcelUploadSetting(model);
		return model.getTaskClassCd();
	}

	public String updateExcelUploadSetting(ExcelUploadSettingModel model) throws Exception {
		excelUploadSettingMapper.updateExcelUploadSetting(model);
		return model.getTaskClassCd();
	}

	public UploadEncryptModel getExcelUploadTemplate(ExcelUploadSettingCriteria defaultParam) throws Exception {
		byte[] encoded = new byte[0];
		AES256Util aes256Util = new AES256Util();
		defaultParam.setTaskClassCd(aes256Util.fullDecode(defaultParam.getTaskClassCd()));
		ExcelUploadSettingModel model = excelUploadSettingMapper.getExcelUploadSetting(defaultParam);
		InputStream is = uploadService.getFileToInputStream(new UploadCriteria("EXCEL_UPLOAD_TEMPLATE", model.getTaskClassCd()));
		encoded = Base64.getEncoder().encode(IOUtils.toByteArray(is));
		return uploadService.getFileByteToEncoding(encoded, defaultParam.getTaskClassCd());
	}
}