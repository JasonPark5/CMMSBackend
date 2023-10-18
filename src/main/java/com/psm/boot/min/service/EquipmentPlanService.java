package com.psm.boot.min.service;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import com.psm.boot.min.controller.EquipmentCausePreventionCriteria;
import com.psm.boot.min.model.*;
import com.psm.boot.sop.controller.ImprovementCriteria;
import com.psm.boot.sop.mapper.ImprovementMapper;
import com.psm.boot.sop.model.ImprovementModel;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ibm.icu.util.ChineseCalendar;
import com.psm.boot.base.config.JasperSettings;
import com.psm.boot.base.utils.CodeVal;
import com.psm.boot.base.utils.Methods;
import com.psm.boot.min.controller.DailyCriteria;
import com.psm.boot.min.controller.EquipmentInspectionCriteria;
import com.psm.boot.min.controller.EquipmentResultItemCriteria;
import com.psm.boot.min.mapper.EquipmentPlanMapper;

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
public class EquipmentPlanService {

    @Autowired
    private EquipmentPlanMapper equipmentPlanMapper;

    @Autowired
    private JasperSettings jasperSettings;

    @Autowired
    private ImprovementMapper improvementMapper;

    public List<EquipmentImportantCycleModel> getCheckCycles(EquipmentInspectionCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getCheckCycles(defaultParam);
    }

    public File getCheckCyclePrint(EquipmentInspectionCriteria defaultParam) throws Exception {

        List<EquipmentImportantCycleModel> data = equipmentPlanMapper.getCheckCycles(defaultParam);
        String outputFileName = "";
        JasperPrint sheet = new JasperPrint();
        String sheetName = new String();
        if (data != null) {


            sheetName = Pattern.compile(jasperSettings.getSheetNameExp()).matcher("기기 중요도 등급 및 점검주기")
                    .replaceAll(" ");

            // 파일경로 setting
            String reportPath = jasperSettings.getEquipCheckCycle();
            String subReportDir = jasperSettings.getEquipCheckCycleSub();

            String fileName = FilenameUtils.getBaseName(reportPath);
            String fileExt = "." + FilenameUtils.getExtension(reportPath);

            File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
            String reportFileName = file.getAbsolutePath();
            outputFileName = Methods.getStoreFilePath() + File.separator + fileName + "_"
                    + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".pdf";

            // Compile the Jasper report from .jrxml to .japser
            JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);

            List<EquipmentInspectionCriteria> datasourcePlant = new ArrayList<EquipmentInspectionCriteria>();
            datasourcePlant.add(defaultParam);
            JRDataSource datasource = new JRBeanCollectionDataSource(datasourcePlant);

            JRDataSource listSource = new JRBeanCollectionDataSource(data);
            // 파라미터값
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("subreport_dir", subReportDir);
            parameters.put("equipCheckcycles", "equip_checkcycles.jasper");
            parameters.put("listSource", listSource);

//            // Fill the report
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, datasource);

            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(new File(outputFileName)));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(false); // remove that it break on new page
            configuration.setDetectCellType(true);
            configuration.setAutoFitPageHeight(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();

            return new File(outputFileName);
        } else {
            return null;
        }
    }

    public List<AnnualInspectionModel> getAnnauls(EquipmentInspectionCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getAnnauls(defaultParam);
    }

    public List<EquipmentPlanModel> getAnnaul(EquipmentInspectionCriteria defaultParam, String equipmentCd, String checkDate) throws Exception {
        defaultParam.setEquipmentCd(equipmentCd);
        defaultParam.setCheckDate(checkDate);
        List<EquipmentPlanModel> equipmentPlanList = equipmentPlanMapper.getAnnaul(defaultParam);
//        for (EquipmentPlanModel equipmentPlan : equipmentPlanList) {
//            if (CollectionUtils.isNotEmpty(equipmentPlanMapper.getResults(new EquipmentResultItemCriteria(defaultParam.getMinEquipmentCheckId())))) {
//                equipmentPlan.setEquipmentResultList(equipmentPlanMapper.getResults(new EquipmentResultItemCriteria(equipmentPlan.getMinEquipmentCheckId())));
//            } else {
//                equipmentPlan.setEquipmentResultList(equipmentPlanMapper.getNewResults(new EquipmentResultItemCriteria(equipmentPlan.getEquipmentCheckKindCd(), equipmentPlan.getEquipmentTypeCd())));
//            }
//            equipmentPlan.setEquipmentImproveModels(equipmentPlanMapper.getEquipmentCheckImproves(new EquipmentCausePreventionCriteria(equipmentPlan.getEquipmentCd(), equipmentPlan.getMinEquipmentCheckId())));
//        }
        return equipmentPlanList;
    }

    public List<EquipmentPlanModel> getPlans(EquipmentInspectionCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getPlans(defaultParam);
    }

    public EquipmentPlanModel getPlan(EquipmentInspectionCriteria defaultParam) throws Exception {
        EquipmentPlanModel equipmentPlan = equipmentPlanMapper.getPlan(defaultParam);

//        defaultParam.setCbmFlag("N");
        if (CollectionUtils.isNotEmpty(equipmentPlanMapper.getResults(defaultParam))) {
            equipmentPlan.setEquipmentResultList(equipmentPlanMapper.getResults(defaultParam));
        } else {
            equipmentPlan.setEquipmentResultList(equipmentPlanMapper.getNewResults(defaultParam));
        }

//        defaultParam.setCbmFlag("Y");
//        if (CollectionUtils.isNotEmpty(equipmentPlanMapper.getResults(defaultParam))) {
//            equipmentPlan.setEquipmentResultCbmList(equipmentPlanMapper.getResults(defaultParam));
//        } else {
//            equipmentPlan.setEquipmentResultCbmList(equipmentPlanMapper.getNewResults(defaultParam));
//        }
        return equipmentPlan;
    }

    public EquipmentPlanModel getFindPlan(EquipmentInspectionCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getFindPlan(defaultParam);
    }

    public int insertPlan(List<EquipmentPlanModel> equipmentPlans) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(equipmentPlans)) {
            EquipmentInspectionCriteria defaultParam = new EquipmentInspectionCriteria();
            for(EquipmentPlanModel equipmentPlan : equipmentPlans) {
                if ("C".equals(equipmentPlan.getEditFlag())) {
                    result += equipmentPlanMapper.insertPlan(equipmentPlan);
                } else if ("U".equals(equipmentPlan.getEditFlag())){
                    result += equipmentPlanMapper.updatePlan(equipmentPlan);
                }
                defaultParam.setCbmFlag("N");
                defaultParam.setEquipmentCd(equipmentPlan.getEquipmentCd());
                List<EquipmentResultModel> resultModels =  equipmentPlanMapper.getNewResults(defaultParam);
                if (CollectionUtils.isNotEmpty(resultModels)) {
                   for (EquipmentResultModel resultModel : resultModels) {
                       resultModel.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
                       equipmentPlanMapper.insertResult(resultModel);
                   }
                }

                defaultParam.setCbmFlag("Y");
                List<EquipmentResultModel> resultModels2 =  equipmentPlanMapper.getNewResults(defaultParam);
                if (CollectionUtils.isNotEmpty(resultModels2)) {
                   for (EquipmentResultModel resultModel : resultModels2) {
                       resultModel.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
                       equipmentPlanMapper.insertResult(resultModel);
                   }
                }
            }
        }
        return result;
    }

    public int updatePlan(List<EquipmentPlanModel> equipmentPlans) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(equipmentPlans)) {
            for(EquipmentPlanModel equipmentPlan : equipmentPlans) {
//                sparePart.getSpareSeq() > 0
                if ("C".equals(equipmentPlan.getEditFlag())) {
                    result += equipmentPlanMapper.insertPlan(equipmentPlan);
                } else if ("U".equals(equipmentPlan.getEditFlag())){
                    result += equipmentPlanMapper.updatePlan(equipmentPlan);
                }

            }
        }
        return result;
    }

    public int completePlan(List<EquipmentPlanModel> equipmentPlans) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(equipmentPlans)) {
            for(EquipmentPlanModel equipmentPlan : equipmentPlans) {
                equipmentPlan.setCheckStatusCd(CodeVal.MIN_CHECK_STATUS_TYPE_2);
                if ("C".equals(equipmentPlan.getEditFlag())) {
                    result += equipmentPlanMapper.insertPlan(equipmentPlan);
                } else if ("U".equals(equipmentPlan.getEditFlag())){
                    result += equipmentPlanMapper.updatePlan(equipmentPlan);
                }

            }
        }
        return result;
    }

    public int deletePlan(List<EquipmentPlanModel> equipmentPlans) throws Exception {
        int result = 0;
        for (EquipmentPlanModel equipmentPlan : equipmentPlans) {
            if (equipmentPlan.getEditFlag() == null || !equipmentPlan.getEditFlag().equals("C")) {
                result += equipmentPlanMapper.deletePlan(equipmentPlan.getMinEquipmentCheckId());
            }
        }
        return result;
    }


    // 결과
    public List<EquipmentResultModel> getResults(EquipmentInspectionCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getResults(defaultParam);
    }

    public List<EquipmentResultModel> getResultItems(EquipmentInspectionCriteria defaultParam, String equipmentCd) throws Exception {
        defaultParam.setEquipmentCd(equipmentCd);
        return equipmentPlanMapper.getNewResults(defaultParam);
    }

    public List<EquipmentResultImproveModel> getResultImproves(EquipmentInspectionCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getResultImproves(defaultParam);
    }

    public String insertResult(EquipmentPlanModel equipmentPlan) throws Exception {
        if (equipmentPlan != null) {
            equipmentPlan.setCheckStatusCd(CodeVal.MIN_CHECK_STATUS_TYPE_2);
            equipmentPlanMapper.insertPlan(equipmentPlan);
            if (CollectionUtils.isNotEmpty(equipmentPlan.getEquipmentResultList())) {
                for (EquipmentResultModel equipmentResult : equipmentPlan.getEquipmentResultList()) {
                    equipmentResult.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
                    if ("C".equals(equipmentResult.getEditFlag())) {
                        equipmentPlanMapper.insertResult(equipmentResult);
                    } else if ("U".equals(equipmentResult.getEditFlag())){
                        equipmentPlanMapper.updateResult(equipmentResult);
                    }
                }
            }
        }
        return equipmentPlan.getMinEquipmentCheckId();
    }

    public int updateResults(List<EquipmentPlanModel> equipmentPlans) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(equipmentPlans)) {
            for (EquipmentPlanModel equipmentPlan : equipmentPlans) {
                equipmentPlan.setCheckStatusCd(CodeVal.MIN_CHECK_STATUS_TYPE_2);
                equipmentPlanMapper.updatePlan(equipmentPlan);
                if (CollectionUtils.isNotEmpty(equipmentPlan.getEquipmentResultList())) {
                    for (EquipmentResultModel equipmentResult : equipmentPlan.getEquipmentResultList()) {
                        equipmentResult.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
                        if ("C".equals(equipmentResult.getEditFlag())) {
                            result += equipmentPlanMapper.insertResult(equipmentResult);
                        } else if ("U".equals(equipmentResult.getEditFlag())){
                            result += equipmentPlanMapper.updateResult(equipmentResult);
                        }
                    }
                }
//                if (CollectionUtils.isNotEmpty(equipmentPlan.getEquipmentResultCbmList())) {
//                    for (EquipmentResultModel equipmentResult : equipmentPlan.getEquipmentResultCbmList()) {
//                        equipmentResult.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
//                        if ("C".equals(equipmentResult.getEditFlag())) {
//                            result += equipmentPlanMapper.insertResult(equipmentResult);
//                        } else if ("U".equals(equipmentResult.getEditFlag())){
//                            result += equipmentPlanMapper.updateResult(equipmentResult);
//                        }
//                    }
//                }
            }

        }
        return result;
    }

    public String updateResult(EquipmentPlanModel equipmentPlan) throws Exception {
        int result = 0;
        if (equipmentPlan != null) {
            equipmentPlan.setCheckStatusCd(CodeVal.MIN_CHECK_STATUS_TYPE_2);
            equipmentPlanMapper.updatePlan(equipmentPlan);
            if (CollectionUtils.isNotEmpty(equipmentPlan.getEquipmentResultList())) {
                for (EquipmentResultModel equipmentResult : equipmentPlan.getEquipmentResultList()) {
                    equipmentResult.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
                    if ("C".equals(equipmentResult.getEditFlag())) {
                        result += equipmentPlanMapper.insertResult(equipmentResult);
                    } else if ("U".equals(equipmentResult.getEditFlag())){
                        result += equipmentPlanMapper.updateResult(equipmentResult);
                    }
                }
            }
//            if (CollectionUtils.isNotEmpty(equipmentPlan.getEquipmentResultCbmList())) {
//                for (EquipmentResultModel equipmentResult : equipmentPlan.getEquipmentResultCbmList()) {
//                    equipmentResult.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
//                    if ("C".equals(equipmentResult.getEditFlag())) {
//                        result += equipmentPlanMapper.insertResult(equipmentResult);
//                    } else if ("U".equals(equipmentResult.getEditFlag())){
//                        result += equipmentPlanMapper.updateResult(equipmentResult);
//                    }
//                }
//            }
        }
        return equipmentPlan.getMinEquipmentCheckId();
    }

    public int saveResultItem(List<EquipmentResultModel> defaultParam) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(defaultParam)) {
            for (EquipmentResultModel equipmentResult : defaultParam) {
                if ("C".equals(equipmentResult.getEditFlag())) {
                    result += equipmentPlanMapper.insertResult(equipmentResult);
                } else if ("U".equals(equipmentResult.getEditFlag())){
                    result += equipmentPlanMapper.updateResult(equipmentResult);
                }
            }
        }
        return result;
    }
    public int completeResult(EquipmentPlanModel equipmentPlan) throws Exception {
        int result = 0;
        if (equipmentPlan != null) {
            equipmentPlan.setCheckStatusCd(CodeVal.MIN_CHECK_STATUS_TYPE_3);
            equipmentPlanMapper.updatePlan(equipmentPlan);
            if (equipmentPlan.getEquipmentCheckKindCd().equals("MCKC000005")) { // 자체
                equipmentPlanMapper.updateRecentDateEquipmentSec(equipmentPlan);
            } else {
                equipmentPlanMapper.updateRecentDateEquipment(equipmentPlan);
            }
            if (CollectionUtils.isNotEmpty(equipmentPlan.getEquipmentResultList())) {
                for (EquipmentResultModel equipmentResult : equipmentPlan.getEquipmentResultList()) {
                    equipmentResult.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
                    if ("C".equals(equipmentResult.getEditFlag())) {
                        equipmentPlanMapper.insertResult(equipmentResult);
                    } else if ("U".equals(equipmentResult.getEditFlag())){
                        equipmentPlanMapper.updateResult(equipmentResult);
                    }
                }
            }
        }
        return result;
    }

    public int completeResults(List<EquipmentPlanModel> defaultParam) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(defaultParam)) {
            for (EquipmentPlanModel equipmentPlan : defaultParam) {
                if (equipmentPlan != null) {
                    equipmentPlan.setCheckStatusCd(CodeVal.MIN_CHECK_STATUS_TYPE_3);
                    equipmentPlanMapper.updatePlan(equipmentPlan);
                    if (equipmentPlan.getEquipmentCheckKindCd().equals("MCKC000005")) { // 자체
                        equipmentPlanMapper.updateRecentDateEquipmentSec(equipmentPlan);
                    } else {
                        equipmentPlanMapper.updateRecentDateEquipment(equipmentPlan);
                    }
                    if (CollectionUtils.isNotEmpty(equipmentPlan.getEquipmentResultList())) {
                        for (EquipmentResultModel equipmentResult : equipmentPlan.getEquipmentResultList()) {
                            equipmentResult.setMinEquipmentCheckId(equipmentPlan.getMinEquipmentCheckId());
                            if ("C".equals(equipmentResult.getEditFlag())) {
                                equipmentPlanMapper.insertResult(equipmentResult);
                            } else if ("U".equals(equipmentResult.getEditFlag())) {
                                equipmentPlanMapper.updateResult(equipmentResult);
                            }
                        }
                    }
                }
            }
        }
        return result;
    }

    public int deleteResult(List<EquipmentPlanModel> equipmentPlans) throws Exception {
        int result = 0;
        for (EquipmentPlanModel equipmentPlan : equipmentPlans) {
            result += equipmentPlanMapper.deletePlan(equipmentPlan.getMinEquipmentCheckId());
            result += equipmentPlanMapper.deleteResult(equipmentPlan.getMinEquipmentCheckId());

        }
        return result;
    }

    public List<DailyModel> getDailyPlans(DailyCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getDailyPlans(defaultParam);
    }

    public DailyModel getDailyPlan(DailyCriteria defaultParam, String dailyCheckId) throws Exception {
        defaultParam.setDailyCheckId(dailyCheckId);
        DailyModel dailyModel = equipmentPlanMapper.getDailyPlan(defaultParam);
        dailyModel.setDailyResultModelList(equipmentPlanMapper.getDailyResults(defaultParam));
        dailyModel.setDailyImproveModelList(equipmentPlanMapper.getDailyImproves(defaultParam));
        return dailyModel;
    }

    public List<ImprovementModel> getDailyImproves(DailyCriteria defaultParam, String dailyCheckResultId, String colKey) throws Exception {
        return improvementMapper.getImprovements(new ImprovementCriteria(
                        "ITT0000070", dailyCheckResultId+"/" +colKey));
    }

    public DailyModel getMobileDailyPlan(DailyCriteria defaultParam) throws Exception {
        DailyModel dailyModel = equipmentPlanMapper.getDailyPlan(defaultParam);
        dailyModel.setDailyResultModelList(equipmentPlanMapper.getDailyResults(defaultParam));

        if (CollectionUtils.isNotEmpty(dailyModel.getDailyResultModelList())) {
            dailyModel.setMobileImproveModelList(improvementMapper.getImprovements(
                    new ImprovementCriteria("ITT0000070",
                            dailyModel.getDailyResultModelList().get(0).getEquipmentCd()+"/"+defaultParam.getDailyCheckId())));
        }
        return dailyModel;
    }

    public DailyModel getMobileDailyPlanEquipments(DailyCriteria defaultParam, String dailyCheckId) throws Exception {
        defaultParam.setDailyCheckId(dailyCheckId);
        DailyModel dailyModel = equipmentPlanMapper.getDailyPlan(defaultParam);
        dailyModel.setEquipList(equipmentPlanMapper.getMobileDailyEquipments(defaultParam));
        return dailyModel;
    }

    public DailyModel getFindDailyPlan(DailyCriteria defaultParam) throws Exception {
        DailyModel dailyModel = equipmentPlanMapper.getFindDailyPlan(defaultParam);
        return dailyModel;
    }

    @Transactional
    public String insertDailyPlan(DailyModel dailyModel) throws Exception {
        dailyModel.setCheckStatusCd(CodeVal.MIN_CHECK_STATUS_TYPE_2);
        equipmentPlanMapper.insertDailyPlan(dailyModel);
        this.subDailySave(dailyModel);
        return dailyModel.getDailyCheckId();
    }

    @Transactional
    public String updateDailyPlan(DailyModel dailyModel) throws Exception {
        equipmentPlanMapper.updateDailyPlan(dailyModel);
        this.subDailySave(dailyModel);
        return dailyModel.getDailyCheckId();
    }

    @Transactional
    public String completeDailyPlan(DailyModel dailyModel) throws Exception {
        equipmentPlanMapper.completeDailyPlan(dailyModel);
        dailyModel.setCheckStatusCd(CodeVal.MIN_CHECK_STATUS_TYPE_3);
        this.subDailySave(dailyModel);
        return dailyModel.getDailyCheckId();
    }

    @Transactional
    public void subDailySave(DailyModel dailyModel) throws Exception {
        if (CollectionUtils.isNotEmpty(dailyModel.getDailyResultModelList())) {
            for (DailyResultModel dailyResultModel : dailyModel.getDailyResultModelList()) {
                dailyResultModel.setDailyCheckId(dailyModel.getDailyCheckId());
                if ("C".equals(dailyResultModel.getEditFlag())) {
                    equipmentPlanMapper.insertDailyResult(dailyResultModel);
                } else if ("U".equals(dailyResultModel.getEditFlag())) {
                    equipmentPlanMapper.updateDailyResult(dailyResultModel);
                }
            }
        }
    }
    @Transactional
    public int deleteDailyPlan(String dailyCheckId) throws Exception {
        int result = 0;
        List<DailyImproveModel> improveList = equipmentPlanMapper.getDeleteDailyImproves(dailyCheckId);
        if (CollectionUtils.isNotEmpty(improveList)) {
            for (DailyImproveModel improveModel : improveList) {
                equipmentPlanMapper.deleteInspectionImprove(improveModel.getSopImprovementId());
            }
        }
        equipmentPlanMapper.deleteDailyPlan(dailyCheckId);
        return result;
    }

    public List<DailyResultModel> getDailyNewResult(DailyCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getDailyNewResult(defaultParam);
    }


    public List<DailyResultModel> getDayByDailyResults(DailyCriteria defaultParam) throws Exception {
        return equipmentPlanMapper.getDayByDailyResults(defaultParam);
    }

    @Transactional
    public String saveDailyNewResult(List<DailyResultModel> dailyResultModelList) throws Exception {
        if(CollectionUtils.isNotEmpty(dailyResultModelList)) {
            for (DailyResultModel dailyResultModel : dailyResultModelList) {
                if ("C".equals(dailyResultModel.getEditFlag())) {
                    equipmentPlanMapper.insertDailyResult(dailyResultModel);
                } else if ("U".equals(dailyResultModel.getEditFlag())) {
                    equipmentPlanMapper.updateDailyResult(dailyResultModel);
                }
            }
        }
        return "";
    }

    public static String[] LunarArray(String year) throws Exception{
        String[] arrLunar = { "0101", "0102" , "0408" , "0814" , "0815" , "0816", "1231"  };

        ChineseCalendar cc = new ChineseCalendar();
        Calendar cal = Calendar.getInstance();
        String[] realLunar = new String[arrLunar.length];
        int sum = 0;
        for (String str : arrLunar) {
            String date = year + arrLunar[sum];
            cc.set(ChineseCalendar.EXTENDED_YEAR, Integer.parseInt(date.substring(0, 4)) + 2637);
            cc.set(ChineseCalendar.MONTH, Integer.parseInt(date.substring(4, 6)) - 1);
            cc.set(ChineseCalendar.DAY_OF_MONTH, Integer.parseInt(date.substring(6)));

            cal.setTimeInMillis(cc.getTimeInMillis());

            int y = cal.get(Calendar.YEAR);
            int m = cal.get(Calendar.MONTH) + 1;
            int d = cal.get(Calendar.DAY_OF_MONTH);
            StringBuffer ret = new StringBuffer();
            ret.append(String.format("%04d", y));
            ret.append(String.format("%02d", m));
            ret.append(String.format("%02d", d));

            realLunar[sum] = ret.toString();
            sum++;
        }
        return realLunar;
    }
}
