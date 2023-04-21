package com.psm.boot.sop.service;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.config.JasperSettings;
import com.psm.boot.base.utils.CodeVal;
import com.psm.boot.base.utils.Methods;
import com.psm.boot.base.utils.aws.AwsS3Util;
import com.psm.boot.common.controller.UploadCriteria;
import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.sop.controller.ImprovementCriteria;
import com.psm.boot.sop.mapper.ImprovementMapper;
import com.psm.boot.sop.model.ImprovementActionUserModel;
import com.psm.boot.sop.model.ImprovementModel;
import com.psm.boot.sop.model.ImprovementOtherModel;
import com.psm.boot.sop.model.ImprovementRateModel;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

@Service
public class ImprovementService {
	@Autowired
	private ImprovementMapper improvementMapper;
	
	@Autowired
	private UploadService uploadService;
	
	@Autowired
	private JasperSettings jasperSettings;
	
	@Autowired
    private AwsS3Util awsS3Util;

    public List<ImprovementModel> getImprovements(ImprovementCriteria defaultParam) throws Exception {
		return improvementMapper.getImprovements(defaultParam);
    }
    
    public List<ImprovementModel> getSuppleImprovements(ImprovementCriteria defaultParam) throws Exception {
    	return improvementMapper.getSuppleImprovements(defaultParam);
    }
    
    public ImprovementModel getImprovement(ImprovementCriteria defaultParam, String sopImprovementId) throws Exception {
    	defaultParam.setSopImprovementId(sopImprovementId);
    	ImprovementModel impr = improvementMapper.getImprovement(defaultParam);
    	impr.setActionUsers(improvementMapper.getImprovementActionUsers(defaultParam));
        return impr;
    }
    
    @Transactional
	public int insertImprovements(List<ImprovementModel> improvementModels) throws Exception {
		if (CollectionUtils.isNotEmpty(improvementModels)) {
			for (ImprovementModel impr : improvementModels) {
				/**
				 * 즉시조치일 경우 조치 전, 후의 사진을 테이블에서 업로드함으로 해당 로직 추가
				 * */
				String tempKey = impr.getSopImprovementId();
				improvementMapper.insertImprovement(impr);
				String key = impr.getSopImprovementId();
				uploadService.updateTaskKeyForTable(new UploadModel("IBM_BEFORE", key, tempKey));
				uploadService.updateTaskKeyForTable(new UploadModel("IBM_AFTER", key, tempKey));
			}
		}
		return 1;
	}
    
    public String insertImprovement(ImprovementModel impr) throws Exception {
		/**
		 * 즉시조치일 경우 조치 전, 후의 사진을 테이블에서 업로드함으로 해당 로직 추가
		 * */
		String tempKey = impr.getSopImprovementId();
		improvementMapper.insertImprovement(impr);
		String key = impr.getSopImprovementId();
		uploadService.updateTaskKeyForTable(new UploadModel("IBM_BEFORE", key, tempKey));
		uploadService.updateTaskKeyForTable(new UploadModel("IBM_AFTER", key, tempKey));
    	return impr.getSopImprovementId();
    }

	public String updateImprovement(ImprovementModel improvementModel) throws Exception {
    	ImprovementCriteria defaultParam = new ImprovementCriteria();
    	defaultParam.setSopImprovementId(improvementModel.getSopImprovementId());
    	ImprovementModel impr = improvementMapper.getImprovement(defaultParam);
    	if (CodeVal.SOP_IBM_STEP_2.equals(impr.getIbmStepCd()) && CodeVal.SOP_IBM_STEP_1.equals(improvementModel.getIbmStepCd())) {
            /**
             * 취소하는 경우 조치자를 clear
             */
    		improvementModel.setActionUsers(new ArrayList<ImprovementActionUserModel>());
    	}
		improvementMapper.updateImprovement(improvementModel);
		
		// 조치자
		improvementMapper.deleteImprovementActionUser(improvementModel.getSopImprovementId());
		if (CollectionUtils.isNotEmpty(improvementModel.getActionUsers())) {
			for (ImprovementActionUserModel actionUser : improvementModel.getActionUsers()) {
				actionUser.setSopImprovementId(improvementModel.getSopImprovementId());
				improvementMapper.insertImprovementActionUser(actionUser);
			}
		}
    	return improvementModel.getSopImprovementId();
	}
    
    @Transactional
    public int deleteImprovement(String sopImprovementId) throws Exception {
    	return improvementMapper.deleteImprovementByKey(sopImprovementId);
    }
    
    @Transactional
    public String approvalImprovement(ImprovementModel improvementModel) throws Exception {
    	this.updateImprovement(improvementModel);
    	return improvementModel.getSopImprovementId();
    }

    public List<ImprovementRateModel> getImprovementTaskStatus(ImprovementCriteria defaultParam) throws Exception {
		return improvementMapper.getImprovementTaskStatus(defaultParam);
    }

    public List<ImprovementRateModel> getImprovementRequestDeptStatus(ImprovementCriteria defaultParam) throws Exception {
		return improvementMapper.getImprovementRequestDeptStatus(defaultParam);
    }

    public List<ImprovementModel> getImprovementStatus(ImprovementCriteria defaultParam) throws Exception {
		return improvementMapper.getImprovementStatus(defaultParam);
    }
    
    public File getImprovementPrint(ImprovementCriteria defaultParam) throws Exception {
        List<ImprovementModel> data = improvementMapper.getImprovements(defaultParam);
        
        if (CollectionUtils.isNotEmpty(data)) {
        	for (ImprovementModel item : data) {
        		UploadModel before = uploadService.getUploadedFileTop(new UploadCriteria("IBM_BEFORE", item.getSopImprovementId()));
        		if (before != null) {
        			item.setBeforeImage(awsS3Util.getUrl(before.getSaveFileNm(), before.getFilePhysicalPath()));
        		}
        		UploadModel after = uploadService.getUploadedFileTop(new UploadCriteria("IBM_AFTER", item.getSopImprovementId()));
        		if (after != null) {
        			item.setAfterImage(awsS3Util.getUrl(after.getSaveFileNm(), after.getFilePhysicalPath()));
        		}
        	}
        }
        
        JRDataSource datasource = new JRBeanCollectionDataSource(data);
        String outputFileName = "";
    	
    	// 파일경로 setting
    	String reportPath = jasperSettings.getImpr();
    	
    	String fileName = FilenameUtils.getBaseName(reportPath);
    	String fileExt = "." + FilenameUtils.getExtension(reportPath);
    	
    	File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
    	String reportFileName = file.getAbsolutePath();
    	outputFileName = Methods.getStoreFilePath() + File.separator + fileName + "_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";
    	
    	// Compile the Jasper report from .jrxml to .japser
    	JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);
        // Fill the report
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<String, Object>(), datasource);
        // Export the report to a PDF
		JRXlsxExporter exporter = new JRXlsxExporter();
		exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
		exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(new File(outputFileName)));
		SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		configuration.setSheetNames(new String[] { "개선결과" }); //sheets names is an array of the different names.
		configuration.setOnePagePerSheet(false); //remove that it break on new page
		configuration.setDetectCellType(true);
    	configuration.setAutoFitPageHeight(true);
    	configuration.setRemoveEmptySpaceBetweenRows(true);
		exporter.setConfiguration(configuration);
		exporter.exportReport();
		
    	return new File(outputFileName);
    }

    public List<ImprovementOtherModel> getOtherImprovements(ImprovementCriteria defaultParam) throws Exception {
		return improvementMapper.getOtherImprovements(defaultParam.getIbmTaskTypeCd(), defaultParam.getRelationTableKey());
    }
}
