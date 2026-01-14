package com.psm.boot.test.service;

import com.psm.boot.base.config.JasperSettings;
import com.psm.boot.base.utils.Methods;
import com.psm.boot.sys.controller.ApprovalCriteria;
import com.psm.boot.sys.mapper.ApprovalMapper;
import com.psm.boot.sys.model.ApprovalLineModel;
import com.psm.boot.sys.model.ApprovalRequestModel;
import com.psm.boot.test.controller.WorkOrderTestCriteria;
import com.psm.boot.test.mapper.WorkOrderTestMapper;
import com.psm.boot.test.mapper.WorkResultTestMapper;
import com.psm.boot.test.model.*;
import com.psm.boot.wod.model.*;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Service
public class WorkOrderTestService {
    @Autowired
    private WorkOrderTestMapper workOrderTestMapper;
    @Autowired
    private WorkResultTestMapper workResultTestMapper;
    @Autowired
    private ApprovalMapper approvalMapper;
    @Autowired
    private JasperSettings jasperSettings;

    // 작업계획 반환
    public List<WorkOrderPlanListTestModel> getWorkOrderPlans(WorkOrderTestCriteria defaultParam) throws Exception {
        return workOrderTestMapper.getWorkOrderPlans(defaultParam);
    }

    // 작업계획 작성 시작 (정비요청 접수)
    @Transactional
    public void updateWorkOrderPlanStart(WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestMapper.updateWorkOrderPlanStart(model);
    }

    // 정비오더 정보 조회
    public WorkOrderPlanDetailTestModel getWorkOrderPlan(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderPlanDetailTestModel model = workOrderTestMapper.getWorkOrderPlan(defaultParam);
        if (StringUtils.isNotBlank(model.getPlanStartDt())) {
            model.setPlanDts(new String[]{model.getPlanStartDt(), model.getPlanEndDt()});
        }
        model.setEquipList(workOrderTestMapper.getWorkOrderPlanEquips(defaultParam));
        model.setCostList(workOrderTestMapper.getWorkOrderPlanCosts(defaultParam));
        model.setWorkList(workOrderTestMapper.getWorkOrderPlanWorks(defaultParam));
        return model;
    }

    // 정비요청 반려/작업취소
    @Transactional
    public void updateWorkOrderPlanCancel(WorkOrderPlanDetailTestModel model) throws Exception {
        ApprovalCriteria defaultParam = new ApprovalCriteria();
        defaultParam.setSysApprovalRequestId(model.getSysApprovalRequestId());
        ApprovalRequestModel approvalRequestModel = new ApprovalRequestModel();
        approvalRequestModel.setApprovalStatusCd("ASC0000002");
        approvalRequestModel.setSysApprovalRequestId(model.getSysApprovalRequestId());
        approvalMapper.updateApprovalRequest(approvalRequestModel);

        int lastLineNo = approvalMapper.getLastLineCount(defaultParam);
        ApprovalLineModel lineModel = new ApprovalLineModel();
        lineModel.setSysApprovalRequestId(model.getSysApprovalRequestId());
        lineModel.setApprovalLineNo(lastLineNo);
        lineModel.setApprovalUserId(model.getChgUserId());
        lineModel.setApprovalDt(model.getChgDt());
        lineModel.setApprovalStatusCd("ASC0000003"); // 접수반려

        approvalMapper.updateApprovalLineNotUpdateSig(lineModel);

        workOrderTestMapper.updateWorkOrderPlanCancel(model);
    }

    // 정산규칙
    public int saveWorkOrderPlanCost(String workPlanId, List<WorkOrderPlanCostTestModel> model) throws Exception {
        int result = 0;
        if (!model.isEmpty()) {
            for (WorkOrderPlanCostTestModel costModel : model) {
                costModel.setWorkPlanId(workPlanId);
                if ("C".equals(costModel.getEditFlag())) {
                    result += workOrderTestMapper.insertWorkOrderPlanCost(costModel);
                } else if ("U".equals(costModel.getEditFlag())) {
                    result += workOrderTestMapper.updateWorkOrderPlanCost(costModel);
                }
            }
        }
        return result;
    }

    // 정비오더 계획 수정
    @Transactional
    public void updateWorkOrderPlan(WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestMapper.updateWorkOrderPlan(model);
        if (CollectionUtils.isNotEmpty(model.getEquipList())) {
            for (WorkOrderPlanEquipTestModel equipModel : model.getEquipList()) {
                if ("C".equals(equipModel.getEditFlag())) {
                    equipModel.setWorkPlanId(model.getWorkPlanId());
                    workOrderTestMapper.insertWorkOrderPlanEquip(equipModel);
                } else if ("U".equals(equipModel.getEditFlag())) {
                    workOrderTestMapper.updateWorkOrderPlanEquip(equipModel);
                }
            }
        }
        saveWorkOrderPlanCost(model.getWorkPlanId(), model.getCostList());
    }

    @Transactional
    public int deleteWorkOrderPlan(String workPlanId) throws Exception {
        WorkOrderPlanDetailTestModel model = new WorkOrderPlanDetailTestModel();
        model.setWorkPlanId(workPlanId);
        workOrderTestMapper.deleteWorkOrderPlanAll(model);
        return workOrderTestMapper.deleteWorkOrderPlan(model);
    }

    public List<WorkOrderPlanEquipTestModel> getWorkOrderPlanEquips(WorkOrderTestCriteria defaultParam) throws Exception {
        return workOrderTestMapper.getWorkOrderPlanEquips(defaultParam);
    }

    @Transactional
    public int deleteWorkOrderPlanEquips(List<WorkOrderPlanEquipTestModel> model) throws Exception {
        int result = 0;
        WorkOrderTestCriteria orderCriteria = new WorkOrderTestCriteria();
        for (WorkOrderPlanEquipTestModel equipModel : model) {
            result += workOrderTestMapper.deleteWorkOrderPlanEquip(equipModel);
            orderCriteria.setWorkPlanId(equipModel.getWorkPlanId());
            orderCriteria.setEquipmentCd(equipModel.getEquipmentCd());

            WorkOrderResultBreakdownTestModel breakdownModel = workOrderTestMapper.getWorkOrderResultBreakdown(orderCriteria);

            workOrderTestMapper.deleteWorkOrderResultBreakdown(breakdownModel);
            workOrderTestMapper.deleteWorkOrderResultBreakdownCode(breakdownModel);

        }
        return result;
    }

    @Transactional
    public int deleteWorkOrderPlanCost(List<WorkOrderPlanCostTestModel> model) throws Exception {
        int result = 0;
        for (WorkOrderPlanCostTestModel costModel : model) {
            result += workOrderTestMapper.deleteWorkOrderPlanCost(costModel);
        }
        return result;
    }

    // 작업계획 S
    public List<WorkOrderPlanWorkTestModel> getWorkOrderPlanWorks(WorkOrderTestCriteria defaultParam) throws Exception {
        return workOrderTestMapper.getWorkOrderPlanWorks(defaultParam);
    }
    public List<WorkOrderPlanWorkTestModel> getCopyWorkOrderPlanWorks(WorkOrderTestCriteria defaultParam) throws Exception {
        List<WorkOrderPlanWorkTestModel> workList = workOrderTestMapper.getWorkOrderPlanWorks(defaultParam);
        return workList;
    }
    public WorkOrderPlanWorkTestModel getWorkOrderPlanWork(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderPlanWorkTestModel model = workOrderTestMapper.getWorkOrderPlanWork(defaultParam);
        model.setWorkDts(new String[]{model.getWorkStartDt(), model.getWorkEndDt()});

        model.setMaterialList(workOrderTestMapper.getWorkOrderPlanMaterials(defaultParam));
        model.setServiceList(workOrderTestMapper.getWorkOrderPlanServices(defaultParam));
        model.setToolList(workOrderTestMapper.getWorkOrderPlanTools(defaultParam));
        model.setSpareList(workOrderTestMapper.getWorkOrderPlanSpares(defaultParam));
        model.setWorkerList(workOrderTestMapper.getWorkOrderPlanWorkers(defaultParam));
        if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
            for (WorkOrderPlanWorkerModel workerModel : model.getWorkerList()) {
                defaultParam.setWorkPlanWorkerId(workerModel.getWorkPlanWorkerId());
                workerModel.setDailyList(workOrderTestMapper.getWorkOrderPlanDailies(defaultParam));
            }
        }
        return model;
    }
    @Transactional
    public String insertWorkOrderPlanWork(WorkOrderPlanWorkTestModel model) throws Exception {
        model.setWorkStartDt(model.getWorkDts()[0]);
        model.setWorkEndDt(model.getWorkDts()[1]);
        int result = workOrderTestMapper.insertWorkOrderPlanWork(model);
        this.subSave(model);
        return model.getWorkPlanWorkId();
    }
    @Transactional
    public String updateWorkOrderPlanWork(WorkOrderPlanWorkTestModel model) throws Exception {
        model.setWorkStartDt(model.getWorkDts()[0]);
        model.setWorkEndDt(model.getWorkDts()[1]);
        int result =workOrderTestMapper.updateWorkOrderPlanWork(model);
        this.subSave(model);
        return model.getWorkPlanWorkId();
    }
    public void subSave(WorkOrderPlanWorkTestModel model) throws Exception {
        if (CollectionUtils.isNotEmpty(model.getMaterialList())) {
            for (WorkOrderPlanMaterialModel materialModel : model.getMaterialList()) {
                if ("C".equals(materialModel.getEditFlag())) {
                    materialModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
                    workOrderTestMapper.insertWorkOrderPlanMaterial(materialModel);
                } else if ("U".equals(materialModel.getEditFlag())) {
                    workOrderTestMapper.updateWorkOrderPlanMaterial(materialModel);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteMaterialList())) {
            for (WorkOrderPlanMaterialModel materialModel : model.getDeleteMaterialList()) {
                workOrderTestMapper.deleteWorkOrderPlanMaterial(materialModel);
            }
        }
        if (CollectionUtils.isNotEmpty(model.getServiceList())) {
            for (WorkOrderPlanServiceModel serviceModel : model.getServiceList()) {
                if ("C".equals(serviceModel.getEditFlag())) {
                    serviceModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
                    workOrderTestMapper.insertWorkOrderPlanService(serviceModel);
                } else if ("U".equals(serviceModel.getEditFlag())) {
                    workOrderTestMapper.updateWorkOrderPlanService(serviceModel);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteServiceList())) {
            for (WorkOrderPlanServiceModel serviceModel : model.getDeleteServiceList()) {
                workOrderTestMapper.deleteWorkOrderPlanService(serviceModel);
            }
        }
        if (CollectionUtils.isNotEmpty(model.getToolList())) {
            for (WorkOrderPlanToolModel toolModel : model.getToolList()) {
                if ("C".equals(toolModel.getEditFlag())) {
                    toolModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
                    workOrderTestMapper.insertWorkOrderPlanTool(toolModel);
                } else if ("U".equals(toolModel.getEditFlag())) {
                    workOrderTestMapper.updateWorkOrderPlanTool(toolModel);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteToolList())) {
            for (WorkOrderPlanToolModel toolModel : model.getDeleteToolList()) {
                workOrderTestMapper.deleteWorkOrderPlanTool(toolModel);
            }
        }
        if (CollectionUtils.isNotEmpty(model.getSpareList())) {
            for (WorkOrderPlanSpareModel spareModel : model.getSpareList()) {
                if ("C".equals(spareModel.getEditFlag())) {
                    spareModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
                    workOrderTestMapper.insertWorkOrderPlanSpare(spareModel);
                } else if ("U".equals(spareModel.getEditFlag())) {
                    workOrderTestMapper.updateWorkOrderPlanSpare(spareModel);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteSpareList())) {
            for (WorkOrderPlanSpareModel spareModel : model.getDeleteSpareList()) {
                workOrderTestMapper.deleteWorkOrderPlanSpare(spareModel);
            }
        }
        if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
            for (WorkOrderPlanWorkerModel workerModel : model.getWorkerList()) {
                if ("C".equals(workerModel.getEditFlag())) {
                    workerModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
                    workOrderTestMapper.insertWorkOrderPlanWorker(workerModel);
                } else if ("U".equals(workerModel.getEditFlag())) {
                    workOrderTestMapper.updateWorkOrderPlanWorker(workerModel);
                }
                if (CollectionUtils.isNotEmpty(workerModel.getDailyList())) {
                    workOrderTestMapper.deleteWorkOrderPlanDailies(workerModel.getWorkPlanWorkerId());
                    for (WorkOrderPlanWorkerDailyModel dailyModel : workerModel.getDailyList()) {
                        dailyModel.setWorkPlanWorkerId(workerModel.getWorkPlanWorkerId());
                        dailyModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
                        dailyModel.setWorkPlanId(model.getWorkPlanId());
                        workOrderTestMapper.insertWorkOrderPlanDaily(dailyModel);
                    }
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteWorkerList())) {
            for (WorkOrderPlanWorkerModel workerModel : model.getDeleteWorkerList()) {
                workOrderTestMapper.deleteWorkOrderPlanDailies(workerModel.getWorkPlanWorkerId());
                workOrderTestMapper.deleteWorkOrderPlanWorker(workerModel);
            }
        }
    }
    @Transactional
    public int deleteWorkOrderPlanWork(String workPlanWorkId) throws Exception {
        WorkOrderPlanWorkTestModel model = new WorkOrderPlanWorkTestModel();
        model.setWorkPlanWorkId(workPlanWorkId);
        return workOrderTestMapper.deleteWorkOrderPlanWork(model);
    }
    // 작업계획 E

    // 일일작업계획 목록
    public List<WorkOrderDailyPlanModel> getWorkOrderDailyPlans(WorkOrderTestCriteria defaultParam) throws Exception {
        List<WorkOrderDailyPlanModel> model = workOrderTestMapper.getWorkOrderDailyPlans(defaultParam);
        if ("Y".equals(defaultParam.getDetailFlag())) {
            List<WorkOrderDailyPlanModel> list = new ArrayList<WorkOrderDailyPlanModel>();
            for(WorkOrderDailyPlanModel dom: model) {
                WorkOrderTestCriteria defaultParam2 = new WorkOrderTestCriteria();
                defaultParam2.setWorkPlanWorkId(dom.getWorkPlanWorkId());
                defaultParam2.setWorkResultDailyId(dom.getWorkResultDailyId());
                list.add(dom);
            }
            return list;
        } else {
            return model;
        }
    }

    // 작업 상태 변경
    @Transactional
    public void updateWorkOrderPlanByStep(WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestMapper.updateWorkOrderPlanByStep(model);
    }

    // 작업지시
    public WorkOrderPlanDetailTestModel getWorkOrderPlanInstruct(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderPlanDetailTestModel model = workOrderTestMapper.getWorkOrderPlanInstruct(defaultParam);
        model.setWorkList(workOrderTestMapper.getWorkOrderPlanWorks(defaultParam));
        return model;
    }
    @Transactional
    public int updateWorkOrderPlanInstruct(WorkOrderPlanDetailTestModel planModel) throws Exception {
        int result = 0;
        workOrderTestMapper.updateWorkOrderPlanInstruct(planModel);
        if (CollectionUtils.isNotEmpty(planModel.getWorkList())) {
            for (WorkOrderPlanWorkTestModel workModel : planModel.getWorkList()) {
                if ("U".equals(workModel.getEditFlag())) {
                    result += workOrderTestMapper.updateWorkOrderPlanWorkInstruct(workModel);
                }
            }
        }
        return result;
    }
    public List<WorkOrderPlanCalendarModel> getWorkOrderPlansCalendar(WorkOrderTestCriteria defaultParam) throws Exception {
        return workOrderTestMapper.getWorkOrderPlansCalendar(defaultParam);
    }

    public WorkOrderPlanDetailTestModel getWorkResultPlan(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderPlanDetailTestModel model = workOrderTestMapper.getWorkResultPlan(defaultParam);
        if (StringUtils.isNotBlank(model.getPlanStartDt())) {
            model.setPlanDts(new String[]{model.getPlanStartDt(), model.getPlanEndDt()});
        }
        model.setCostList(workOrderTestMapper.getWorkOrderPlanCosts(defaultParam));
        model.setEquipList(workOrderTestMapper.getWorkOrderPlanEquips(defaultParam));
        model.setWorkResultList(workResultTestMapper.getWorkOrderResultWorks(defaultParam));
        return model;
    }
    public WorkOrderPlanDetailTestModel getWorkOrderCopyPlan(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderPlanDetailTestModel model = workOrderTestMapper.getWorkOrderPlan(defaultParam);
        model.setEquipList(workOrderTestMapper.getWorkOrderPlanEquips(defaultParam));
        model.setCostList(workOrderTestMapper.getWorkOrderPlanCosts(defaultParam));
        model.setWorkList(workOrderTestMapper.getWorkOrderPlanWorks(defaultParam));

        if (CollectionUtils.isNotEmpty(model.getWorkList())) {
            for (WorkOrderPlanWorkTestModel workModel : model.getWorkList()) {
                defaultParam.setWorkPlanWorkId(workModel.getWorkPlanWorkId());
                workModel.setMaterialList(workOrderTestMapper.getWorkOrderPlanMaterials(defaultParam));
                workModel.setServiceList(workOrderTestMapper.getWorkOrderPlanServices(defaultParam));
                workModel.setToolList(workOrderTestMapper.getWorkOrderPlanTools(defaultParam));
                workModel.setWorkerList(workOrderTestMapper.getWorkOrderPlanWorkers(defaultParam));
            }
        }
        return model;
    }
    public WorkOrderPlanDetailTestModel getWorkOrderFindPlan(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderPlanDetailTestModel model = workOrderTestMapper.getWorkOrderFindPlan(defaultParam);

        if (model != null) {
            model.setEquipList(workOrderTestMapper.getWorkOrderPlanEquips(defaultParam));
            model.setCostList(workOrderTestMapper.getWorkOrderPlanCosts(defaultParam));
            model.setWorkList(workOrderTestMapper.getWorkOrderPlanWorks(defaultParam));

            if (CollectionUtils.isNotEmpty(model.getWorkList())) {
                for (WorkOrderPlanWorkTestModel workModel : model.getWorkList()) {
                    defaultParam.setWorkPlanWorkId(workModel.getWorkPlanWorkId());
                    workModel.setMaterialList(workOrderTestMapper.getWorkOrderPlanMaterials(defaultParam));
                    workModel.setServiceList(workOrderTestMapper.getWorkOrderPlanServices(defaultParam));
                    workModel.setToolList(workOrderTestMapper.getWorkOrderPlanTools(defaultParam));
                    workModel.setWorkerList(workOrderTestMapper.getWorkOrderPlanWorkers(defaultParam));
                }
            }
        }
        return model;
    }

    @Transactional
    public void copyWorkOrder(WorkOrderPlanDetailTestModel model) throws Exception {
        WorkOrderTestCriteria defaultParam = new WorkOrderTestCriteria();
        workOrderTestMapper.insertWorkOrderPlan(model);
        defaultParam.setWorkPlanId(model.getWorkPlanId());
        // 관련설비 저장
        if (CollectionUtils.isNotEmpty(model.getEquipList())) {
            for (WorkOrderPlanEquipTestModel _dom1 : model.getEquipList()) {
                _dom1.setWorkPlanId(model.getWorkPlanId());
                _dom1.setRegUserId(model.getRegUserId());
                workOrderTestMapper.insertWorkOrderPlanEquip(_dom1);
            }
        }
        // 관련 코스트센터 저장
        if (CollectionUtils.isNotEmpty(model.getCostList())) {
            for (WorkOrderPlanCostTestModel _dom2 : model.getCostList()) {
                _dom2.setWorkPlanId(model.getWorkPlanId());
                _dom2.setRegUserId(model.getRegUserId());
                workOrderTestMapper.insertWorkOrderPlanCost(_dom2);
            }
        }
        // 작업계획
        if (CollectionUtils.isNotEmpty(model.getWorkList())) {
            for (WorkOrderPlanWorkTestModel _dom3 : model.getWorkList()) {
                _dom3.setWorkPlanId(model.getWorkPlanId());
                _dom3.setRegUserId(model.getRegUserId());
                workOrderTestMapper.insertWorkOrderPlanWork(_dom3);
                defaultParam.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
                // 작업자
                if (CollectionUtils.isNotEmpty(_dom3.getWorkerList())) {
                    for (WorkOrderPlanWorkerModel _subDom0 : _dom3.getWorkerList()) {
                        _subDom0.setWorkPlanId(model.getWorkPlanId());
                        _subDom0.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
                        workOrderTestMapper.insertWorkOrderPlanWorker(_subDom0);
                    }
                }
                // 서비스
                if (CollectionUtils.isNotEmpty(_dom3.getServiceList())) {
                    for (WorkOrderPlanServiceModel _subDom1 : _dom3.getServiceList()) {
                        _subDom1.setWorkPlanId(model.getWorkPlanId());
                        _subDom1.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
                        workOrderTestMapper.insertWorkOrderPlanService(_subDom1);
                    }
                }
                // 자재
                if (CollectionUtils.isNotEmpty(_dom3.getMaterialList())) {
                    for (WorkOrderPlanMaterialModel _subDom2 : _dom3.getMaterialList()) {
                        _subDom2.setWorkPlanId(model.getWorkPlanId());
                        _subDom2.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
                        workOrderTestMapper.insertWorkOrderPlanMaterial(_subDom2);
                    }
                }
                // 공구비
                if (CollectionUtils.isNotEmpty(_dom3.getToolList())) {
                    for (WorkOrderPlanToolModel _subDom3 : _dom3.getToolList()) {
                        _subDom3.setWorkPlanId(model.getWorkPlanId());
                        _subDom3.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
                        workOrderTestMapper.insertWorkOrderPlanTool(_subDom3);
                    }
                }
            }
        }
    }

    @Transactional
    public int insertWorkOrderPlanEquip(List<WorkOrderPlanEquipTestModel> model) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(model)) {
            for (WorkOrderPlanEquipTestModel dom : model) {
                if ("C".equals(dom.getEditFlag())) {
                    workOrderTestMapper.insertWorkOrderPlanEquip(dom);
                }
            }
        }
        return result;
    }

    @Transactional
    public void insertWorkOrderPlan(WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestMapper.insertWorkOrderPlan(model);
        if (CollectionUtils.isNotEmpty(model.getEquipList())) {
            for (WorkOrderPlanEquipTestModel dom : model.getEquipList()) {
                if ("C".equals(dom.getEditFlag())) {
                    dom.setWorkPlanId(model.getWorkPlanId());
                    workOrderTestMapper.insertWorkOrderPlanEquip(dom);
                }
            }
        }
        saveWorkOrderPlanCost(model.getWorkPlanId(), model.getCostList());
    }

    @Transactional
    public int updateWorkOrderPlanReciptFlag(WorkOrderPlanDetailTestModel model) throws Exception {
        return workOrderTestMapper.updateWorkOrderPlanReciptFlag(model);
    }
    @Transactional
    public int deleteWorkOrderPlanEquip(String equipmentCd, String workPlanId) throws Exception {
        int result = 0;
        WorkOrderPlanEquipTestModel dom = new WorkOrderPlanEquipTestModel();
        WorkOrderTestCriteria orderCriteria = new WorkOrderTestCriteria();
        dom.setEquipmentCd(equipmentCd);
        dom.setWorkPlanId(workPlanId);
        result += workOrderTestMapper.deleteWorkOrderPlanEquip(dom);

        orderCriteria.setWorkPlanId(dom.getWorkPlanId());
        orderCriteria.setEquipmentCd(dom.getEquipmentCd());

        WorkOrderResultBreakdownTestModel breakdownModel = workOrderTestMapper.getWorkOrderResultBreakdown(orderCriteria);

        workOrderTestMapper.deleteWorkOrderResultBreakdown(breakdownModel);
        workOrderTestMapper.deleteWorkOrderResultBreakdownCode(breakdownModel);
        return result;
    }

    // 작업계획 작업자재
    public List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterials(WorkOrderTestCriteria defaultParam) throws Exception {
        return workOrderTestMapper.getWorkOrderPlanMaterials(defaultParam);
    }
    public int saveWorkOrderPlanMaterial(List<WorkOrderPlanMaterialModel> model) throws Exception {
        int result = 0;
        for (WorkOrderPlanMaterialModel dom : model) {
            if (dom.getEditFlag().equals("C")) {
                result += workOrderTestMapper.insertWorkOrderPlanMaterial(dom);
            } else if (dom.getEditFlag().equals("U")) {
                result += workOrderTestMapper.updateWorkOrderPlanMaterial(dom);
            }
        }
        return result;
    }
    @Transactional
    public int deleteWorkOrderPlanMaterial(List<WorkOrderPlanMaterialModel> model) throws Exception {
        int result = 0;
        for (WorkOrderPlanMaterialModel dom : model) {
            result += workOrderTestMapper.deleteWorkOrderPlanMaterial(dom);
        }
        return result;
    }

    // 작업계획 작업자재
    public List<WorkOrderPlanServiceModel> getWorkOrderPlanServices(WorkOrderTestCriteria defaultParam) throws Exception {
        return workOrderTestMapper.getWorkOrderPlanServices(defaultParam);
    }
    public int saveWorkOrderPlanService(List<WorkOrderPlanServiceModel> model) throws Exception {
        int result = 0;
        for (WorkOrderPlanServiceModel dom : model) {
            if (dom.getEditFlag().equals("C")) {
                result += workOrderTestMapper.insertWorkOrderPlanService(dom);
            } else if (dom.getEditFlag().equals("U")) {
                result += workOrderTestMapper.updateWorkOrderPlanService(dom);
            }
        }
        return result;
    }
    @Transactional
    public int deleteWorkOrderPlanService(List<WorkOrderPlanServiceModel> model) throws Exception {
        int result = 0;
        for (WorkOrderPlanServiceModel dom : model) {
            result += workOrderTestMapper.deleteWorkOrderPlanService(dom);
        }
        return result;
    }

    public WorkOrderPlanWorkSubModel getWorkOrderPlanAllSubs(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderPlanWorkSubModel subModel = new WorkOrderPlanWorkSubModel();
        subModel.setMaterialList(workOrderTestMapper.getWorkOrderPlanAllMaterials(defaultParam));
        subModel.setServiceList(workOrderTestMapper.getWorkOrderPlanAllServices(defaultParam));
        return subModel;
    }
    public List<WorkOrderPlanWorkerModel> getWorkOrderPlanAllWorkers(WorkOrderTestCriteria defaultParam) throws Exception {
        List<WorkOrderPlanWorkerModel> workList = workOrderTestMapper.getWorkOrderPlanAllWorkers(defaultParam);
        if (CollectionUtils.isNotEmpty(workList)) {
            for (WorkOrderPlanWorkerModel workerModel : workList) {
                defaultParam.setWorkPlanWorkerId(workerModel.getWorkPlanWorkerId());
                workerModel.setDailyList(workOrderTestMapper.getWorkOrderPlanDailies(defaultParam));
            }
        }
        return workList;
    }

    // 작업계획 S
    public List<WorkOrderResultWorkModel> getWorkOrderResultWorks(WorkOrderTestCriteria defaultParam) throws Exception {
        return workResultTestMapper.getWorkOrderResultWorks(defaultParam);
    }
    public WorkOrderResultWorkModel getWorkOrderResultWork(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderResultWorkModel model = workResultTestMapper.getWorkOrderResultWork(defaultParam);
        model.setWorkDts(new String[]{model.getWorkStartDt(), model.getWorkEndDt()});

        model.setMaterialList(workResultTestMapper.getWorkOrderResultMaterials(defaultParam));
        model.setServiceList(workResultTestMapper.getWorkOrderResultServices(defaultParam));
        model.setToolList(workResultTestMapper.getWorkOrderResultTools(defaultParam));
        model.setSpareList(workResultTestMapper.getWorkOrderResultSpares(defaultParam));
        model.setWorkerList(workResultTestMapper.getWorkOrderResultWorkers(defaultParam));
        if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
            for (WorkOrderResultWorkerModel workerModel : model.getWorkerList()) {
                defaultParam.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
                workerModel.setDailyList(workResultTestMapper.getWorkOrderResultDailies(defaultParam));
            }
        }
        return model;
    }

    @Transactional
    public String insertWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception {
        model.setWorkStartDt(model.getWorkDts()[0]);
        model.setWorkEndDt(model.getWorkDts()[1]);
        workResultTestMapper.insertWorkOrderResultWork(model);
        this.subSave2(model);
        return model.getWorkResultWorkId();
    }
    @Transactional
    public String updateWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception {
        model.setWorkStartDt(model.getWorkDts()[0]);
        model.setWorkEndDt(model.getWorkDts()[1]);
        workResultTestMapper.updateWorkOrderResultWork(model);
        this.subSave2(model);
        return model.getWorkResultWorkId();
    }

    @Transactional
    public int deleteWorkOrderResultWork(String workResultWorkId) throws Exception {
        WorkOrderResultWorkModel model = new WorkOrderResultWorkModel();
        model.setWorkResultWorkId(workResultWorkId);
        return workResultTestMapper.deleteWorkOrderResultWork(model);
    }

    public void subSave2(WorkOrderResultWorkModel model) throws Exception {
        if (CollectionUtils.isNotEmpty(model.getMaterialList())) {
            for (WorkOrderResultMaterialModel materialModel : model.getMaterialList()) {
                if ("C".equals(materialModel.getEditFlag())) {
                    materialModel.setWorkResultWorkId(model.getWorkResultWorkId());
                    workResultTestMapper.insertWorkOrderResultMaterial(materialModel);
                } else if ("U".equals(materialModel.getEditFlag())) {
                    workResultTestMapper.updateWorkOrderResultMaterial(materialModel);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteMaterialList())) {
            for (WorkOrderResultMaterialModel materialModel : model.getDeleteMaterialList()) {
                workResultTestMapper.deleteWorkOrderResultMaterial(materialModel);
            }
        }
        if (CollectionUtils.isNotEmpty(model.getServiceList())) {
            for (WorkOrderResultServiceModel serviceModel : model.getServiceList()) {
                if ("C".equals(serviceModel.getEditFlag())) {
                    serviceModel.setWorkResultWorkId(model.getWorkResultWorkId());
                    workResultTestMapper.insertWorkOrderResultService(serviceModel);
                } else if ("U".equals(serviceModel.getEditFlag())) {
                    workResultTestMapper.updateWorkOrderResultService(serviceModel);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteServiceList())) {
            for (WorkOrderResultServiceModel serviceModel : model.getDeleteServiceList()) {
                workResultTestMapper.deleteWorkOrderResultService(serviceModel);
            }
        }
        if (CollectionUtils.isNotEmpty(model.getToolList())) {
            for (WorkOrderResultToolModel toolModel : model.getToolList()) {
                if ("C".equals(toolModel.getEditFlag())) {
                    toolModel.setWorkResultWorkId(model.getWorkResultWorkId());
                    workResultTestMapper.insertWorkOrderResultTool(toolModel);
                } else if ("U".equals(toolModel.getEditFlag())) {
                    workResultTestMapper.updateWorkOrderResultTool(toolModel);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteToolList())) {
            for (WorkOrderResultToolModel toolModel : model.getDeleteToolList()) {
                workResultTestMapper.deleteWorkOrderResultTool(toolModel);
            }
        }
        if (CollectionUtils.isNotEmpty(model.getSpareList())) {
            for (WorkOrderResultSpareModel spareModel : model.getSpareList()) {
                if ("C".equals(spareModel.getEditFlag())) {
                    spareModel.setWorkResultWorkId(model.getWorkResultWorkId());
                    workResultTestMapper.insertWorkOrderResultSpare(spareModel);
                } else if ("U".equals(spareModel.getEditFlag())) {
                    workResultTestMapper.updateWorkOrderResultSpare(spareModel);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteSpareList())) {
            for (WorkOrderResultSpareModel spareModel : model.getDeleteSpareList()) {
                workResultTestMapper.deleteWorkOrderResultSpare(spareModel);
            }
        }
        if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
            for (WorkOrderResultWorkerModel workerModel : model.getWorkerList()) {
                if ("C".equals(workerModel.getEditFlag())) {
                    workerModel.setWorkResultWorkId(model.getWorkResultWorkId());
                    workResultTestMapper.insertWorkOrderResultWorker(workerModel);
                } else if ("U".equals(workerModel.getEditFlag())) {
                    workResultTestMapper.updateWorkOrderResultWorker(workerModel);
                }
                if (CollectionUtils.isNotEmpty(workerModel.getDailyList())) {
                    workResultTestMapper.deleteWorkOrderResultDailies(workerModel.getWorkResultWorkerId());
                    for (WorkOrderResultWorkerDailyModel dailyModel : workerModel.getDailyList()) {
                        dailyModel.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
                        dailyModel.setWorkResultWorkId(model.getWorkResultWorkId());
                        dailyModel.setWorkPlanId(model.getWorkPlanId());
                        workResultTestMapper.insertWorkOrderResultDaily(dailyModel);
                    }
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDeleteWorkerList())) {
            for (WorkOrderResultWorkerModel workerModel : model.getDeleteWorkerList()) {
                workResultTestMapper.deleteWorkOrderResultDailies(workerModel.getWorkResultWorkerId());
                workResultTestMapper.deleteWorkOrderResultWorker(workerModel);
            }
        }
    }

    public WorkOrderResultBreakdownTestModel getPrevBreakdownDate(WorkOrderTestCriteria defaultParam) throws Exception {
        return workOrderTestMapper.getPrevBreakdownDate(defaultParam);
    }

    // 작업결과 고장정보
    public WorkOrderResultBreakdownTestModel getWorkOrderResultBreakdown(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderResultBreakdownTestModel model = workOrderTestMapper.getWorkOrderResultBreakdown(defaultParam);
        if (model != null) {
            defaultParam.setWorkResultBreakdownId(model.getWorkResultBreakdownId());
            model.setActionList(workOrderTestMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "ACTION"));
            model.setCauseList(workOrderTestMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "CAUSE"));
            model.setPhenomenonList(workOrderTestMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "PHENOMENON"));
            model.setActions(new String[] {});
            model.setCauses(new String[] {});
            model.setPhenomenons(new String[] {});
            return model;
        } else {
            WorkOrderResultBreakdownTestModel modelsave = new WorkOrderResultBreakdownTestModel();
            modelsave.setRegUserId(defaultParam.getUserId());
            modelsave.setEquipmentCd(defaultParam.getEquipmentCd());
            modelsave.setWorkPlanId(defaultParam.getWorkPlanId());
            modelsave.setBreakdownFlag("N");
            workOrderTestMapper.insertWorkOrderResultBreakdown(modelsave);
            return modelsave;
        }
    }
    @Transactional
    public int insertWorkOrderResultBreakdown(WorkOrderResultBreakdownTestModel model) throws Exception {
        int result = workOrderTestMapper.insertWorkOrderResultBreakdown(model);
        for(WorkOrderResultBreakdownCodeTestModel dom: model.getActionList()) {
            workOrderTestMapper.insertWorkOrderResultBreakdownCode(dom);
        }
        for(WorkOrderResultBreakdownCodeTestModel dom: model.getCauseList()) {
            workOrderTestMapper.insertWorkOrderResultBreakdownCode(dom);
        }
        for(WorkOrderResultBreakdownCodeTestModel dom: model.getPhenomenonList()) {
            workOrderTestMapper.insertWorkOrderResultBreakdownCode(dom);
        }
        return result;
    }
    @Transactional
    public int updateWorkOrderResultBreakdown(WorkOrderResultBreakdownTestModel model) throws Exception {
        int result = workOrderTestMapper.updateWorkOrderResultBreakdown(model);
        workOrderTestMapper.deleteWorkOrderResultBreakdownCode(model);
        for(WorkOrderResultBreakdownCodeTestModel dom: model.getActionList()) {
            workOrderTestMapper.insertWorkOrderResultBreakdownCode(dom);
        }
        for(WorkOrderResultBreakdownCodeTestModel dom: model.getCauseList()) {
            workOrderTestMapper.insertWorkOrderResultBreakdownCode(dom);
        }
        for(WorkOrderResultBreakdownCodeTestModel dom: model.getPhenomenonList()) {
            workOrderTestMapper.insertWorkOrderResultBreakdownCode(dom);
        }
        return result;
    }

    public WorkOrderResultWorkDailyModel getWorkOrderResultWorkDaily(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderResultWorkDailyModel model = workResultTestMapper.getWorkOrderResultWorkDaily(defaultParam);
        model.setWorkerList(workResultTestMapper.getWorkOrderResultWorkerAndDaily(defaultParam));
        return model;
    }
    @Transactional
    public WorkOrderResultWorkDailyModel insertWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception {
        workResultTestMapper.insertWorkOrderResultWorkDaily(model);
        for (WorkOrderResultWorkerModel workerModel : model.getWorkerList()) {
            WorkOrderResultWorkerDailyModel dailyModel = new WorkOrderResultWorkerDailyModel();
            dailyModel.setWorkDate(model.getWorkDt());
            dailyModel.setWorkTime(workerModel.getWorkTime());
            dailyModel.setWorkPlanId(workerModel.getWorkPlanId());
            dailyModel.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
            dailyModel.setWorkResultDailyId(workerModel.getWorkResultDailyId());
            dailyModel.setWorkResultWorkId(workerModel.getWorkResultWorkId());


            if ("C".equals(workerModel.getEditFlag())) {
                workResultTestMapper.insertWorkOrderResultDaily(dailyModel);
            } else if ("U".equals(workerModel.getEditFlag())) {
                workResultTestMapper.updateWorkOrderResultDaily(dailyModel);
            }
        }

        return model;
    }
    @Transactional
    public WorkOrderResultWorkDailyModel updateWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception {
        if ("WDRC999999".equals(model.getWorkEndFlag())) { // 작업삭제 시
            workResultTestMapper.insertWorkOrderResultWorkDaily(model);
        } else {
            workResultTestMapper.updateWorkOrderResultWorkDaily(model);

            if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
                for (WorkOrderResultWorkerModel workerModel : model.getWorkerList()) {
                    WorkOrderResultWorkerDailyModel dailyModel = new WorkOrderResultWorkerDailyModel();
                    dailyModel.setWorkDate(model.getWorkDt());
                    dailyModel.setWorkTime(workerModel.getWorkTime());
                    dailyModel.setWorkPlanId(workerModel.getWorkPlanId());
                    dailyModel.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
                    dailyModel.setWorkResultDailyId(workerModel.getWorkResultDailyId());
                    dailyModel.setWorkResultWorkId(workerModel.getWorkResultWorkId());


                    if ("C".equals(workerModel.getEditFlag())) {
                        workResultTestMapper.insertWorkOrderResultDaily(dailyModel);
                    } else if ("U".equals(workerModel.getEditFlag())) {
                        workResultTestMapper.updateWorkOrderResultDaily(dailyModel);
                    }
                }
            }

        }
        return model;
    }
    public List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers(WorkOrderTestCriteria defaultParam) throws Exception {
        List<WorkOrderResultWorkerModel> workList = workResultTestMapper.getWorkOrderResultAllWorkers(defaultParam);
        if (CollectionUtils.isNotEmpty(workList)) {
            for (WorkOrderResultWorkerModel workerModel : workList) {
                defaultParam.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
                workerModel.setDailyList(workResultTestMapper.getWorkOrderResultDailies(defaultParam));
            }
        }
        return workList;
    }
    public List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers2(WorkOrderTestCriteria defaultParam) throws Exception {
        List<WorkOrderResultWorkerModel> workList = workResultTestMapper.getWorkOrderResultAllWorkers2(defaultParam);
        if (CollectionUtils.isNotEmpty(workList)) {
            for (WorkOrderResultWorkerModel workerModel : workList) {
                defaultParam.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
                workerModel.setDailyList(workResultTestMapper.getWorkOrderResultDailies(defaultParam));
            }
        }
        return workList;
    }

    public List<WorkOrderResultMaintanenceCostModel> getWorkOrderResultMaintanenceCosts(WorkOrderTestCriteria defaultParam) throws Exception {
        return workOrderTestMapper.getWorkOrderResultMaintanenceCosts(defaultParam);
    }
    public WorkOrderResultWorkSubModel getWorkOrderResultAllSubs(WorkOrderTestCriteria defaultParam) throws Exception {
        WorkOrderResultWorkSubModel subModel = new WorkOrderResultWorkSubModel();
        subModel.setMaterialList(workResultTestMapper.getWorkOrderResultAllMaterials(defaultParam));
        subModel.setServiceList(workResultTestMapper.getWorkOrderResultAllServices(defaultParam));
        return subModel;
    }


    public File printWorkOrder(WorkOrderTestCriteria defaultParam, String workPlanId) throws Exception {
        defaultParam.setWorkPlanId(workPlanId);
        WorkOrderPlanDetailTestModel data = workOrderTestMapper.getWorkOrderPlan(defaultParam);

        String outputFileName = "";
        JasperPrint sheet = new JasperPrint();
        String sheetName = new String();
        if (data != null) {


            sheetName = Pattern.compile(jasperSettings.getSheetNameExp()).matcher("작업계획서")
                    .replaceAll(" ");

            // 파일경로 setting
            String reportPath = jasperSettings.getWorkAllPlan();
            String subReportDir = jasperSettings.getWorkAllPlanSub();

            String fileName = FilenameUtils.getBaseName(reportPath);
            String fileExt = "." + FilenameUtils.getExtension(reportPath);

            File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
            String reportFileName = file.getAbsolutePath();
            outputFileName = Methods.getStoreFilePath() + File.separator + fileName + "_"
                    + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";

            // Compile the Jasper report from .jrxml to .japser
            JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);

            List<WorkOrderPlanDetailTestModel> mstList = new ArrayList<>();
            mstList.add(data);
            JRDataSource datasource = new JRBeanCollectionDataSource(mstList);
            // 작업계획
            List<WorkOrderPlanWorkTestModel> workList = workOrderTestMapper.getWorkOrderPlanWorks(defaultParam);
            JRDataSource datasourceWork = new JRBeanCollectionDataSource(workList);
            // 서비스
//            List<WorkOrderPlanServiceModel> serviceList = workOrderTestMapper.getWorkOrderPlanServicesPrint(defaultParam);
//            JRDataSource datasourceService = new JRBeanCollectionDataSource(serviceList);
//            // 자재
//            List<WorkOrderPlanMaterialModel> materialList = workOrderTestMapper.getWorkOrderPlanMaterialsPrint(defaultParam);
//            JRDataSource datasourceMaterial = new JRBeanCollectionDataSource(materialList);
            // 파라미터값
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("subreport_dir", subReportDir);
            parameters.put("datasourceWork", datasourceWork);
//            parameters.put("datasourceService", datasourceService);
//            parameters.put("datasourceMaterial", datasourceMaterial);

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

    public File printWorkOrderWork(WorkOrderTestCriteria defaultParam) throws Exception {
        
        // 1. 유효성 검사
        if (defaultParam.getWorkList() == null || defaultParam.getWorkList().length == 0) {
            return null;
        }

        // 2. 단일 파일 여부 체크
        boolean isSingle = (defaultParam.getWorkList().length == 1);

        // 3. 기본 경로 및 폴더 설정 (항상 임시 폴더를 생성해서 작업함)
        String reportPath = jasperSettings.getWorkPlan();
        String subReportDir = jasperSettings.getWorkPlanSub();
        String fileName = FilenameUtils.getBaseName(reportPath);
        String fileExt = "." + FilenameUtils.getExtension(reportPath);

        // Jasper 리포트 원본 파일 가져오기
        File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
        String reportFileName = file.getAbsolutePath();

        // 결과물이 저장될 임시 폴더 경로 생성 (파일명_날짜시간)
        String tempFolderName = fileName + "_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String fullPath = Methods.getStoreFilePath() + File.separator + tempFolderName;

        File folder = new File(fullPath);
        folder.setExecutable(false, true);
        folder.setReadable(true);
        folder.setWritable(false, true);

        if (!folder.exists()) {
            folder.mkdir();
        }

        // 4. 반복문: 엑셀 파일 생성
        for (String workPlanWorkId : defaultParam.getWorkList()) {
            defaultParam.setWorkPlanWorkId(workPlanWorkId);
            WorkOrderPlanWorkTestModel workModel = workOrderTestMapper.getWorkOrderPlanWorkPrint(defaultParam);

            // --- 데이터 조회 (기존 로직 유지) ---
            List<WorkOrderPlanServiceModel> serviceList = workOrderTestMapper.getWorkOrderPlanServicesPrint(defaultParam);
            JRDataSource datasourceService = new JRBeanCollectionDataSource(serviceList);

            List<WorkOrderPlanMaterialModel> materialList = workOrderTestMapper.getWorkOrderPlanMaterialsPrint(defaultParam);
            JRDataSource datasourceMaterial = new JRBeanCollectionDataSource(materialList);

            List<WorkOrderPlanToolModel> toolList = workOrderTestMapper.getWorkOrderPlanTools(defaultParam);
            JRDataSource datasourceTool = new JRBeanCollectionDataSource(toolList);

            List<WorkOrderPlanWorkerModel> workList = workOrderTestMapper.getWorkOrderPlanWorkers(defaultParam);
            if (CollectionUtils.isNotEmpty(workList)) {
                if ((workList.size() % 2) == 1) {
                    workList.add(new WorkOrderPlanWorkerModel());
                }
            }

            // 작업자 좌/우 분배
            int count = 1;
            List<WorkOrderPlanWorkerModel> leftWorker = new ArrayList<>();
            List<WorkOrderPlanWorkerModel> rightWorker = new ArrayList<>();
            for (WorkOrderPlanWorkerModel workerModel : workList) {
                if ((count % 2) == 1) {
                    leftWorker.add(workerModel);
                } else {
                    rightWorker.add(workerModel);
                }
                count++;
            }
            JRDataSource datasourceWorker1 = new JRBeanCollectionDataSource(leftWorker);
            JRDataSource datasourceWorker2 = new JRBeanCollectionDataSource(rightWorker);

            // --- Jasper Report 컴파일 및 파라미터 설정 ---
            JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);

            List<WorkOrderPlanWorkTestModel> mstList = new ArrayList<>();
            mstList.add(workModel);
            JRDataSource datasource = new JRBeanCollectionDataSource(mstList);

            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("subreport_dir", subReportDir);
            parameters.put("datasourceService", datasourceService);
            parameters.put("datasourceMaterial", datasourceMaterial);
            parameters.put("datasourceTool", datasourceTool);
            parameters.put("datasourceWorker1", datasourceWorker1);
            parameters.put("datasourceWorker2", datasourceWorker2);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, datasource);

            // --- 엑셀 파일 내보내기 ---
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));

            // 파일명 생성 (특수문자 제거 등 안전처리 권장)
            String safeWorkName = workModel.getWorkPlanWorkName().replaceAll("[\\\\/:*?\"<>|]", "_");
            String outputExcelName = safeWorkName + "(" + workModel.getWorkDtsStr() + ") 작업 지시서.xlsx";

            // 폴더 안에 파일 생성
            File outputFile = new File(folder.getAbsolutePath() + File.separator + outputExcelName);

            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputFile));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(false);
            configuration.setDetectCellType(true);
            configuration.setAutoFitPageHeight(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        }

        // 5. 결과 반환 (핵심 수정 부분)
        if (isSingle) {
            // [CASE 1] 파일이 1개일 때: 압축하지 않고 해당 엑셀 파일을 그대로 리턴
            File[] files = folder.listFiles((dir, name) -> name.endsWith(".xlsx"));
            if (files != null && files.length > 0) {
                return files[0]; // 엑셀 파일 리턴
            } else {
                throw new Exception("Excel file creation failed.");
            }
        } else {
            // [CASE 2] 파일이 여러 개일 때: 폴더를 압축해서 ZIP 파일 리턴
            String zipFileName = fullPath + ".zip";
            ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFileName));
            File[] fileList = folder.listFiles();

            if (fileList != null) {
                byte[] buf = new byte[1024];
                for (File file1 : fileList) {
                    // 폴더 내 엑셀 파일만 압축 (혹시 모를 시스템 파일 제외)
                    if(file1.isFile() && file1.getName().endsWith(".xlsx")) {
                        FileInputStream in = new FileInputStream(file1);
                        zos.putNextEntry(new ZipEntry(file1.getName()));
                        int len;
                        while ((len = in.read(buf)) > 0) {
                            zos.write(buf, 0, len);
                        }
                        zos.closeEntry();
                        in.close();
                    }
                }
            }
            zos.close();

            // (선택사항) 압축 후 원본 엑셀 파일들이 있는 폴더 삭제 로직을 추가할 수 있음
            return new File(zipFileName); // ZIP 파일 리턴
        }
    }

    public File printWorkOrderInstruct(WorkOrderTestCriteria defaultParam, String workPlanId) throws Exception {
        defaultParam.setWorkPlanId(workPlanId);
        List<WorkOrderPlanListTestModel> data = workOrderTestMapper.getWorkOrderPlans(defaultParam);
        byte[] bytes = new byte[0];
        InputStream inputStream = null;

        String outputFileName = "";
        JasperPrint sheet = new JasperPrint();
        String sheetName = new String();
        if (data.get(0) != null) {
            // 계획 결재정보
            JRDataSource apprSource = null;
            if (StringUtils.isNotEmpty(data.get(0).getSysApprovalRequestId())) {
                ApprovalCriteria defaultParam2 = new ApprovalCriteria();
                defaultParam2.setSysApprovalRequestId(data.get(0).getSysApprovalRequestId());
                defaultParam2.setApprovalTypeCd("APTC002007");
                List<ApprovalLineModel> apprLines = approvalMapper.getApprovalLines(defaultParam2);
                if (CollectionUtils.isNotEmpty(apprLines)) {
                    for (ApprovalLineModel al : apprLines) {
                        if (al != null && StringUtils.isNotBlank(al.getElectronSignature())) {
                            byte[] decodedBytes = Base64.getDecoder().decode(al.getElectronSignature().split(",")[1]);
                            ByteArrayInputStream sigStream = new ByteArrayInputStream(decodedBytes);
                            al.setSignStream(sigStream);
                        }
                    }
                    apprSource = new JRBeanCollectionDataSource(apprLines);
                    data.get(0).setSignStream1(apprLines.get(0).getSignStream());
                    data.get(0).setSignStream2(apprLines.get(1).getSignStream());
                    data.get(0).setApprovalName1(apprLines.get(0).getApprovalUserName());
                    data.get(0).setApprovalName2(apprLines.get(1).getApprovalUserName());
                    data.get(0).setApprovalDt1(apprLines.get(0).getApprovalDt());
                    data.get(0).setApprovalDt2(apprLines.get(1).getApprovalDt());
                }
            }
            // 설비
            List<WorkOrderPlanEquipTestModel> equips = workOrderTestMapper.getWorkOrderPlanEquips(defaultParam);
            JRDataSource equipSource = new JRBeanCollectionDataSource(equips);
            // 작업계획
            List<WorkOrderPlanWorkTestModel> plans = workOrderTestMapper.getWorkOrderPlanWorks(defaultParam);
            JRDataSource planSource = new JRBeanCollectionDataSource(plans);
            // 소요자재
            List<WorkOrderPlanMaterialModel> mtrls = workOrderTestMapper.getWorkOrderPlanMaterials(defaultParam);
            JRDataSource mtrlSource = new JRBeanCollectionDataSource(mtrls);
            // 외주서비스
            List<WorkOrderPlanServiceModel> services = workOrderTestMapper.getWorkOrderPlanServices(defaultParam);
            JRDataSource serviceSource = new JRBeanCollectionDataSource(services);
            // 작업자
            List<WorkOrderPlanWorkTestModel> plans2 = workOrderTestMapper.getWorkOrderPlanWorks2(defaultParam);
            List<String> days = Methods.getBetweenDates(plans2.get(0).getWorkStartDtMin(), plans2.get(0).getWorkEndDtMax());
            defaultParam.setDays(days);
            List<WorkOrderPlanWorkerModel> workers = workOrderTestMapper.getWorkOrderPlanAllWorkers(defaultParam);
            JRDataSource workerSource = new JRBeanCollectionDataSource(workers);

            // 파일경로 setting
            String reportPath = jasperSettings.getWorkInstruct();
            String subReportDir = jasperSettings.getWorkInstructSub();

            String fileName = FilenameUtils.getBaseName(reportPath);
            String fileExt = "." + FilenameUtils.getExtension(reportPath);

            File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
            String reportFileName = file.getAbsolutePath();
            outputFileName = Methods.getStoreFilePath() + File.separator + fileName + "_"
                    + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";

            // Compile the Jasper report from .jrxml to .japser
            JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);

            List<WorkOrderPlanListTestModel> mstList = new ArrayList<>();
            mstList.add(data.get(0));
            JRDataSource datasource = new JRBeanCollectionDataSource(mstList);
            // 파라미터값
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("subreport_dir", subReportDir);
            parameters.put("apprSource", apprSource);
            parameters.put("equipSource", equipSource);
            parameters.put("planSource", planSource);
            parameters.put("mtrlSource", mtrlSource);
            parameters.put("serviceSource", serviceSource);
            parameters.put("workerSource", workerSource);
//            // Fill the report
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, datasource);

            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(new File(outputFileName)));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(false); // remove that it break on new page
            configuration.setDetectCellType(true);
            configuration.setAutoFitPageHeight(true);
            configuration.setSheetNames(new String[] { "작업지시서" });
            exporter.setConfiguration(configuration);
            exporter.exportReport();

            return new File(outputFileName);
        } else {
            return null;
        }
    }

}
