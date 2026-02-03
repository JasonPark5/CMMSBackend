package com.psm.boot.wod.service;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import com.psm.boot.base.config.GlobalSettings;
import com.psm.boot.base.config.JasperSettings;
import com.psm.boot.base.utils.Methods;
import com.psm.boot.base.utils.aws.AwsS3Util;
import com.psm.boot.common.controller.UploadCriteria;
import com.psm.boot.common.mapper.UploadMapper;
import com.psm.boot.common.model.UploadModel;
import com.psm.boot.wod.mapper.WorkResultMapper;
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

import com.psm.boot.sys.controller.ApprovalCriteria;
import com.psm.boot.sys.mapper.ApprovalMapper;
import com.psm.boot.sys.model.ApprovalLineModel;
import com.psm.boot.sys.model.ApprovalRequestModel;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.mapper.WorkOrderMapper;

@Service
public class WorkOrderService {
	@Autowired
	private WorkOrderMapper workOrderMapper;
	@Autowired
	private WorkResultMapper workResultMapper;
	@Autowired
	private ApprovalMapper approvalMapper;
	@Autowired
	private JasperSettings jasperSettings;
	@Autowired
	private UploadMapper uploadMapper;
	@Autowired
 	private GlobalSettings globalSettings;
	@Autowired
	private AwsS3Util awsS3Util;

	// 일일작업계획 목록
    public List<WorkOrderDailyPlanModel> getWorkOrderDailyPlans(WorkOrderCriteria defaultParam) throws Exception {
    	List<WorkOrderDailyPlanModel> model = workOrderMapper.getWorkOrderDailyPlans(defaultParam);
    	if ("Y".equals(defaultParam.getDetailFlag())) {
    		List<WorkOrderDailyPlanModel> list = new ArrayList<WorkOrderDailyPlanModel>();
    		for(WorkOrderDailyPlanModel dom: model) {
    			WorkOrderCriteria defaultParam2 = new WorkOrderCriteria();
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
	public void updateWorkOrderPlanByStep(WorkOrderPlanModel model) throws Exception {
		workOrderMapper.updateWorkOrderPlanByStep(model);
	}	

	// 작업계획 작성 시작 (작업요청서 있는 경우)
	@Transactional
	public void updateWorkOrderPlanStart(WorkOrderPlanModel model) throws Exception {
		workOrderMapper.updateWorkOrderPlanStart(model);
	}	
	// 작업취소
	@Transactional
	public void updateWorkOrderPlanCancel(WorkOrderPlanModel model) throws Exception {
		ApprovalCriteria defaultParam = new ApprovalCriteria();
		defaultParam.setSysApprovalRequestId(model.getSysApprovalRequestId());
		ApprovalRequestModel approvalRequestModel = new ApprovalRequestModel();
		approvalRequestModel.setApprovalStatusCd("ASC0000002"); // 반려
		approvalRequestModel.setSysApprovalRequestId(model.getSysApprovalRequestId());
		approvalMapper.updateApprovalRequest(approvalRequestModel);

		int lastLineNo = approvalMapper.getLastLineCount(defaultParam);
		ApprovalLineModel lineModel = new ApprovalLineModel();
		lineModel.setSysApprovalRequestId(model.getSysApprovalRequestId());
		lineModel.setApprovalLineNo(lastLineNo);
		lineModel.setApprovalUserId(model.getChgUserId());
		lineModel.setApprovalDt(model.getChgDt());
	  	lineModel.setApprovalStatusCd("ASC0000003"); // 접수반려
//	  	lineModel.setReturnReason(model.getRefusalReason()); // 반려사유

	  	approvalMapper.updateApprovalLineNotUpdateSig(lineModel);

		workOrderMapper.updateWorkOrderPlanCancel(model);
	}
	// 작업지시
    public WorkOrderPlanModel getWorkOrderPlanInstruct(WorkOrderCriteria defaultParam) throws Exception {
		WorkOrderPlanModel model = workOrderMapper.getWorkOrderPlanInstruct(defaultParam);
		model.setWorkList(workOrderMapper.getWorkOrderPlanWorks(defaultParam));
		return model;
    }
	@Transactional
	public int updateWorkOrderPlanInstruct(WorkOrderPlanModel planModel) throws Exception {
		int result = 0;
		workOrderMapper.updateWorkOrderPlanInstruct(planModel);
		if (CollectionUtils.isNotEmpty(planModel.getWorkList())) {
			for (WorkOrderPlanWorkModel workModel : planModel.getWorkList()) {
				if ("U".equals(workModel.getEditFlag())) {
					result += workOrderMapper.updateWorkOrderPlanWorkInstruct(workModel);
				}
			}
		}
		return result;
	}
	// 작업계획
    public List<WorkOrderPlanModel> getWorkOrderPlans(WorkOrderCriteria defaultParam) throws Exception {
		// 관련 설비 문자열 -> 배열 변환
		if (!"".equals(defaultParam.getEquipmentCds())) {
			defaultParam.setEquipmentCdList(
					defaultParam.getEquipmentCds() == null ? Collections.emptyList()
							: Arrays.stream(defaultParam.getEquipmentCds().split(","))
							.map(String::trim)
							.filter(s -> !s.isEmpty())
							.distinct()
							.collect(Collectors.toList())
			);
		}
		return workOrderMapper.getWorkOrderPlans(defaultParam);
    }
    public List<WorkOrderPlanCalendarModel> getWorkOrderPlansCalendar(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlansCalendar(defaultParam);
    }
    public WorkOrderPlanModel getWorkOrderPlan(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderPlanModel model = workOrderMapper.getWorkOrderPlan(defaultParam);
		if (StringUtils.isNotBlank(model.getPlanStartDt())) {
			model.setPlanDts(new String[]{model.getPlanStartDt(), model.getPlanEndDt()});
		}
		model.setEquipList(workOrderMapper.getWorkOrderPlanEquips(defaultParam));
    	model.setCostList(workOrderMapper.getWorkOrderPlanCosts(defaultParam));
    	model.setWorkList(workOrderMapper.getWorkOrderPlanWorks(defaultParam));
		return model;
    }
	public WorkOrderPlanModel getWorkResultPlan(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderPlanModel model = workOrderMapper.getWorkResultPlan(defaultParam);
		if (StringUtils.isNotBlank(model.getPlanStartDt())) {
			model.setPlanDts(new String[]{model.getPlanStartDt(), model.getPlanEndDt()});
		}
    	model.setCostList(workOrderMapper.getWorkOrderPlanCosts(defaultParam));
    	model.setEquipList(workOrderMapper.getWorkOrderPlanEquips(defaultParam));
    	model.setWorkResultList(workResultMapper.getWorkOrderResultWorks(defaultParam));
		return model;
    }
    public WorkOrderPlanModel getWorkOrderCopyPlan(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderPlanModel model = workOrderMapper.getWorkOrderPlan(defaultParam);
    	model.setEquipList(workOrderMapper.getWorkOrderPlanEquips(defaultParam));
    	model.setCostList(workOrderMapper.getWorkOrderPlanCosts(defaultParam));
    	model.setWorkList(workOrderMapper.getWorkOrderPlanWorks(defaultParam));

		if (CollectionUtils.isNotEmpty(model.getWorkList())) {
			for (WorkOrderPlanWorkModel workModel : model.getWorkList()) {
				defaultParam.setWorkPlanWorkId(workModel.getWorkPlanWorkId());
				workModel.setMaterialList(workOrderMapper.getWorkOrderPlanMaterials(defaultParam));
				workModel.setServiceList(workOrderMapper.getWorkOrderPlanServices(defaultParam));
				workModel.setToolList(workOrderMapper.getWorkOrderPlanTools(defaultParam));
				workModel.setWorkerList(workOrderMapper.getWorkOrderPlanWorkers(defaultParam));
			}
		}
		return model;
    }
    public WorkOrderPlanModel getWorkOrderFindPlan(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderPlanModel model = workOrderMapper.getWorkOrderFindPlan(defaultParam);

		if (model != null) {
			model.setEquipList(workOrderMapper.getWorkOrderPlanEquips(defaultParam));
			model.setCostList(workOrderMapper.getWorkOrderPlanCosts(defaultParam));
			model.setWorkList(workOrderMapper.getWorkOrderPlanWorks(defaultParam));

			if (CollectionUtils.isNotEmpty(model.getWorkList())) {
				for (WorkOrderPlanWorkModel workModel : model.getWorkList()) {
					defaultParam.setWorkPlanWorkId(workModel.getWorkPlanWorkId());
					workModel.setMaterialList(workOrderMapper.getWorkOrderPlanMaterials(defaultParam));
					workModel.setServiceList(workOrderMapper.getWorkOrderPlanServices(defaultParam));
					workModel.setToolList(workOrderMapper.getWorkOrderPlanTools(defaultParam));
					workModel.setWorkerList(workOrderMapper.getWorkOrderPlanWorkers(defaultParam));
				}
			}
		}
		return model;
    }

	@Transactional
	public void copyWorkOrder(WorkOrderPlanModel model) throws Exception {
		WorkOrderCriteria defaultParam = new WorkOrderCriteria();
		workOrderMapper.insertWorkOrderPlan(model);
		defaultParam.setWorkPlanId(model.getWorkPlanId());
		// 관련설비 저장
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (WorkOrderPlanEquipModel _dom1 : model.getEquipList()) {
				_dom1.setWorkPlanId(model.getWorkPlanId());
				_dom1.setRegUserId(model.getRegUserId());
				workOrderMapper.insertWorkOrderPlanEquip(_dom1);
			}
		}
		// 관련 코스트센터 저장
		if (CollectionUtils.isNotEmpty(model.getCostList())) {
			for (WorkOrderPlanCostModel _dom2 : model.getCostList()) {
				_dom2.setWorkPlanId(model.getWorkPlanId());
				_dom2.setRegUserId(model.getRegUserId());
				workOrderMapper.insertWorkOrderPlanCost(_dom2);
			}
		}
		// 작업계획
		if (CollectionUtils.isNotEmpty(model.getWorkList())) {
			for (WorkOrderPlanWorkModel _dom3 : model.getWorkList()) {
				_dom3.setWorkPlanId(model.getWorkPlanId());
				_dom3.setRegUserId(model.getRegUserId());
				workOrderMapper.insertWorkOrderPlanWork(_dom3);
				defaultParam.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
				// 작업자
				if (CollectionUtils.isNotEmpty(_dom3.getWorkerList())) {
					for (WorkOrderPlanWorkerModel _subDom0 : _dom3.getWorkerList()) {
						_subDom0.setWorkPlanId(model.getWorkPlanId());
						_subDom0.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
						workOrderMapper.insertWorkOrderPlanWorker(_subDom0);
					}
				}
				// 서비스
				if (CollectionUtils.isNotEmpty(_dom3.getServiceList())) {
					for (WorkOrderPlanServiceModel _subDom1 : _dom3.getServiceList()) {
						_subDom1.setWorkPlanId(model.getWorkPlanId());
						_subDom1.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
						workOrderMapper.insertWorkOrderPlanService(_subDom1);
					}
				}
				// 자재
				if (CollectionUtils.isNotEmpty(_dom3.getMaterialList())) {
					for (WorkOrderPlanMaterialModel _subDom2 : _dom3.getMaterialList()) {
						_subDom2.setWorkPlanId(model.getWorkPlanId());
						_subDom2.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
						workOrderMapper.insertWorkOrderPlanMaterial(_subDom2);
					}
				}
				// 공구비
				if (CollectionUtils.isNotEmpty(_dom3.getToolList())) {
					for (WorkOrderPlanToolModel _subDom3 : _dom3.getToolList()) {
						_subDom3.setWorkPlanId(model.getWorkPlanId());
						_subDom3.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
						workOrderMapper.insertWorkOrderPlanTool(_subDom3);
					}
				}
			}
		}
	}

	// 정비요청(통지)이 있는 작업계획에서 '불러오기' 통해 저장하는 경우
	@Transactional
	public void copyWorkOrderExistsRequest(WorkOrderPlanModel model) throws Exception {
		workOrderMapper.deleteWorkOrderPlanAll(model);
		// 관련설비 저장
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (WorkOrderPlanEquipModel _dom1 : model.getEquipList()) {
				_dom1.setWorkPlanId(model.getWorkPlanId());
				_dom1.setRegUserId(model.getRegUserId());
				workOrderMapper.insertWorkOrderPlanEquip(_dom1);
			}
		}
		// 관련 코스트센터 저장
		if (CollectionUtils.isNotEmpty(model.getCostList())) {
			for (WorkOrderPlanCostModel _dom2 : model.getCostList()) {
				_dom2.setWorkPlanId(model.getWorkPlanId());
				_dom2.setRegUserId(model.getRegUserId());
				workOrderMapper.insertWorkOrderPlanCost(_dom2);
			}
		}
		// 작업계획
		if (CollectionUtils.isNotEmpty(model.getWorkList())) {
			for (WorkOrderPlanWorkModel _dom3 : model.getWorkList()) {
				_dom3.setWorkPlanId(model.getWorkPlanId());
				_dom3.setRegUserId(model.getRegUserId());
				workOrderMapper.insertWorkOrderPlanWork(_dom3);
				// 작업자
				if (CollectionUtils.isNotEmpty(_dom3.getWorkerList())) {
					for (WorkOrderPlanWorkerModel _subDom0 : _dom3.getWorkerList()) {
						_subDom0.setWorkPlanId(model.getWorkPlanId());
						_subDom0.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
						workOrderMapper.insertWorkOrderPlanWorker(_subDom0);
					}
				}
				// 서비스
				if (CollectionUtils.isNotEmpty(_dom3.getServiceList())) {
					for (WorkOrderPlanServiceModel _subDom1 : _dom3.getServiceList()) {
						_subDom1.setWorkPlanId(model.getWorkPlanId());
						_subDom1.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
						workOrderMapper.insertWorkOrderPlanService(_subDom1);
					}
				}
				// 자재
				if (CollectionUtils.isNotEmpty(_dom3.getMaterialList())) {
					for (WorkOrderPlanMaterialModel _subDom2 : _dom3.getMaterialList()) {
						_subDom2.setWorkPlanId(model.getWorkPlanId());
						_subDom2.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
						workOrderMapper.insertWorkOrderPlanMaterial(_subDom2);
					}
				}
				// 공구비
				if (CollectionUtils.isNotEmpty(_dom3.getToolList())) {
					for (WorkOrderPlanToolModel _subDom3 : _dom3.getToolList()) {
						_subDom3.setWorkPlanId(model.getWorkPlanId());
						_subDom3.setWorkPlanWorkId(_dom3.getWorkPlanWorkId());
						workOrderMapper.insertWorkOrderPlanTool(_subDom3);
					}
				}
			}
		}
	}

	// 작업계획별 대상설비
    public List<WorkOrderPlanEquipModel> getWorkOrderPlanEquips(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlanEquips(defaultParam);
    }
	@Transactional
	public int insertWorkOrderPlanEquip(List<WorkOrderPlanEquipModel> model) throws Exception {
		int result = 0;
        if (CollectionUtils.isNotEmpty(model)) {
            for (WorkOrderPlanEquipModel dom : model) {
                if ("C".equals(dom.getEditFlag())) {
                    workOrderMapper.insertWorkOrderPlanEquip(dom);
                }
            }
        }
		return result;
	}
	@Transactional
	public int updateWorkOrderPlanReciptFlag(WorkOrderPlanModel model) throws Exception {
		return workOrderMapper.updateWorkOrderPlanReciptFlag(model);
	}
	@Transactional
	public int deleteWorkOrderPlanEquips(List<WorkOrderPlanEquipModel> model) throws Exception {
		int result = 0;
		WorkOrderCriteria orderCriteria = new WorkOrderCriteria();
		for (WorkOrderPlanEquipModel dom : model) {
			result += workOrderMapper.deleteWorkOrderPlanEquip(dom);
			orderCriteria.setWorkPlanId(dom.getWorkPlanId());
			orderCriteria.setEquipmentCd(dom.getEquipmentCd());

			WorkOrderResultBreakdownModel breakdownModel = workOrderMapper.getWorkOrderResultBreakdown(orderCriteria);

			workOrderMapper.deleteWorkOrderResultBreakdown(breakdownModel);
			workOrderMapper.deleteWorkOrderResultBreakdownCode(breakdownModel);

		}
		return result;
	}
	@Transactional
	public int deleteWorkOrderPlanEquip(String equipmentCd, String workPlanId) throws Exception {
		int result = 0;
		WorkOrderPlanEquipModel dom = new WorkOrderPlanEquipModel();
		WorkOrderCriteria orderCriteria = new WorkOrderCriteria();
		dom.setEquipmentCd(equipmentCd);
		dom.setWorkPlanId(workPlanId);
		result += workOrderMapper.deleteWorkOrderPlanEquip(dom);

		orderCriteria.setWorkPlanId(dom.getWorkPlanId());
		orderCriteria.setEquipmentCd(dom.getEquipmentCd());

		WorkOrderResultBreakdownModel breakdownModel = workOrderMapper.getWorkOrderResultBreakdown(orderCriteria);

		workOrderMapper.deleteWorkOrderResultBreakdown(breakdownModel);
		workOrderMapper.deleteWorkOrderResultBreakdownCode(breakdownModel);
		return result;
	}

	// 작업계획 S
    public List<WorkOrderPlanWorkModel> getWorkOrderPlanWorks(WorkOrderCriteria defaultParam) throws Exception {
			return workOrderMapper.getWorkOrderPlanWorks(defaultParam);
    }
    public List<WorkOrderPlanWorkModel> getCopyWorkOrderPlanWorks(WorkOrderCriteria defaultParam) throws Exception {
		List<WorkOrderPlanWorkModel> workList = workOrderMapper.getWorkOrderPlanWorks(defaultParam);
		return workList;
    }
    public WorkOrderPlanWorkModel getWorkOrderPlanWork(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderPlanWorkModel model = workOrderMapper.getWorkOrderPlanWork(defaultParam);
    	model.setWorkDts(new String[]{model.getWorkStartDt(), model.getWorkEndDt()});

		model.setMaterialList(workOrderMapper.getWorkOrderPlanMaterials(defaultParam));
		model.setServiceList(workOrderMapper.getWorkOrderPlanServices(defaultParam));
		model.setToolList(workOrderMapper.getWorkOrderPlanTools(defaultParam));
		model.setSpareList(workOrderMapper.getWorkOrderPlanSpares(defaultParam));
		model.setWorkerList(workOrderMapper.getWorkOrderPlanWorkers(defaultParam));
		if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
			for (WorkOrderPlanWorkerModel workerModel : model.getWorkerList()) {
				defaultParam.setWorkPlanWorkerId(workerModel.getWorkPlanWorkerId());
				workerModel.setDailyList(workOrderMapper.getWorkOrderPlanDailies(defaultParam));
			}
		}
    	return model;
    }
	@Transactional
	public String insertWorkOrderPlanWork(WorkOrderPlanWorkModel model) throws Exception {
		model.setWorkStartDt(model.getWorkDts()[0]);
		model.setWorkEndDt(model.getWorkDts()[1]);
		int result = workOrderMapper.insertWorkOrderPlanWork(model);
		this.subSave(model);
		return model.getWorkPlanWorkId();
	}
	@Transactional
	public String updateWorkOrderPlanWork(WorkOrderPlanWorkModel model) throws Exception {
		model.setWorkStartDt(model.getWorkDts()[0]);
		model.setWorkEndDt(model.getWorkDts()[1]);
		int result =workOrderMapper.updateWorkOrderPlanWork(model);
		this.subSave(model);
		return model.getWorkPlanWorkId();
	}
	public void subSave(WorkOrderPlanWorkModel model) throws Exception {
		if (CollectionUtils.isNotEmpty(model.getMaterialList())) {
			for (WorkOrderPlanMaterialModel materialModel : model.getMaterialList()) {
				if ("C".equals(materialModel.getEditFlag())) {
					materialModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
					workOrderMapper.insertWorkOrderPlanMaterial(materialModel);
				} else if ("U".equals(materialModel.getEditFlag())) {
					workOrderMapper.updateWorkOrderPlanMaterial(materialModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteMaterialList())) {
			for (WorkOrderPlanMaterialModel materialModel : model.getDeleteMaterialList()) {
				workOrderMapper.deleteWorkOrderPlanMaterial(materialModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getServiceList())) {
			for (WorkOrderPlanServiceModel serviceModel : model.getServiceList()) {
				if ("C".equals(serviceModel.getEditFlag())) {
					serviceModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
					workOrderMapper.insertWorkOrderPlanService(serviceModel);
				} else if ("U".equals(serviceModel.getEditFlag())) {
					workOrderMapper.updateWorkOrderPlanService(serviceModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteServiceList())) {
			for (WorkOrderPlanServiceModel serviceModel : model.getDeleteServiceList()) {
				workOrderMapper.deleteWorkOrderPlanService(serviceModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getToolList())) {
			for (WorkOrderPlanToolModel toolModel : model.getToolList()) {
				if ("C".equals(toolModel.getEditFlag())) {
					toolModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
					workOrderMapper.insertWorkOrderPlanTool(toolModel);
				} else if ("U".equals(toolModel.getEditFlag())) {
					workOrderMapper.updateWorkOrderPlanTool(toolModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteToolList())) {
			for (WorkOrderPlanToolModel toolModel : model.getDeleteToolList()) {
				workOrderMapper.deleteWorkOrderPlanTool(toolModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getSpareList())) {
			for (WorkOrderPlanSpareModel spareModel : model.getSpareList()) {
				if ("C".equals(spareModel.getEditFlag())) {
					spareModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
					workOrderMapper.insertWorkOrderPlanSpare(spareModel);
				} else if ("U".equals(spareModel.getEditFlag())) {
					workOrderMapper.updateWorkOrderPlanSpare(spareModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteSpareList())) {
			for (WorkOrderPlanSpareModel spareModel : model.getDeleteSpareList()) {
				workOrderMapper.deleteWorkOrderPlanSpare(spareModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
			for (WorkOrderPlanWorkerModel workerModel : model.getWorkerList()) {
				if ("C".equals(workerModel.getEditFlag())) {
					workerModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
					workOrderMapper.insertWorkOrderPlanWorker(workerModel);
				} else if ("U".equals(workerModel.getEditFlag())) {
					workOrderMapper.updateWorkOrderPlanWorker(workerModel);
				}
				if (CollectionUtils.isNotEmpty(workerModel.getDailyList())) {
					workOrderMapper.deleteWorkOrderPlanDailies(workerModel.getWorkPlanWorkerId());
					for (WorkOrderPlanWorkerDailyModel dailyModel : workerModel.getDailyList()) {
						dailyModel.setWorkPlanWorkerId(workerModel.getWorkPlanWorkerId());
						dailyModel.setWorkPlanWorkId(model.getWorkPlanWorkId());
						dailyModel.setWorkPlanId(model.getWorkPlanId());
						workOrderMapper.insertWorkOrderPlanDaily(dailyModel);
					}
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteWorkerList())) {
			for (WorkOrderPlanWorkerModel workerModel : model.getDeleteWorkerList()) {
				workOrderMapper.deleteWorkOrderPlanDailies(workerModel.getWorkPlanWorkerId());
				workOrderMapper.deleteWorkOrderPlanWorker(workerModel);
			}
		}
	}
	@Transactional
	public int deleteWorkOrderPlanWork(String workPlanWorkId) throws Exception {
		WorkOrderPlanWorkModel model = new WorkOrderPlanWorkModel();
		model.setWorkPlanWorkId(workPlanWorkId);
		return workOrderMapper.deleteWorkOrderPlanWork(model);
	}
	// 작업계획 E

	
	// 작업계획 작업자재
    public List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterials(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlanMaterials(defaultParam);
    }
	public int saveWorkOrderPlanMaterial(List<WorkOrderPlanMaterialModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanMaterialModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderPlanMaterial(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderPlanMaterial(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderPlanMaterial(List<WorkOrderPlanMaterialModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanMaterialModel dom : model) {
			result += workOrderMapper.deleteWorkOrderPlanMaterial(dom);
		}
		return result;
	}
	
	// 작업계획 작업자재
    public List<WorkOrderPlanServiceModel> getWorkOrderPlanServices(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlanServices(defaultParam);
    }
	public int saveWorkOrderPlanService(List<WorkOrderPlanServiceModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanServiceModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderPlanService(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderPlanService(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderPlanService(List<WorkOrderPlanServiceModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanServiceModel dom : model) {
			result += workOrderMapper.deleteWorkOrderPlanService(dom);
		}
		return result;
	}
	
	
	@Transactional
	public void insertWorkOrderPlan(WorkOrderPlanModel model) throws Exception {
		workOrderMapper.insertWorkOrderPlan(model);
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (WorkOrderPlanEquipModel dom : model.getEquipList()) {
				if ("C".equals(dom.getEditFlag())) {
					dom.setWorkPlanId(model.getWorkPlanId());
					workOrderMapper.insertWorkOrderPlanEquip(dom);
				}
			}
		}
		saveWorkOrderPlanCost(model.getWorkPlanId(), model.getCostList());
	}	
	@Transactional
	public void updateWorkOrderPlan(WorkOrderPlanModel model) throws Exception {
		workOrderMapper.updateWorkOrderPlan(model);
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (WorkOrderPlanEquipModel dom : model.getEquipList()) {
				if ("C".equals(dom.getEditFlag())) {
					dom.setWorkPlanId(model.getWorkPlanId());
					workOrderMapper.insertWorkOrderPlanEquip(dom);
				} else if ("U".equals(dom.getEditFlag())) {
					workOrderMapper.updateWorkOrderPlanEquip(dom);
				}
			}
		}
		saveWorkOrderPlanCost(model.getWorkPlanId(),model.getCostList());
	}	
	@Transactional
	public int deleteWorkOrderPlan(String workPlanId) throws Exception {
		WorkOrderPlanModel model = new WorkOrderPlanModel();
		model.setWorkPlanId(workPlanId);
		workOrderMapper.deleteWorkOrderPlanAll(model);
		return workOrderMapper.deleteWorkOrderPlan(model);
	}

	// 정산규칙

    public List<WorkOrderPlanCostModel> getWorkOrderPlanCosts(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlanCosts(defaultParam);
    }
	public int saveWorkOrderPlanCost(String workPlanId, List<WorkOrderPlanCostModel> model) throws Exception {
		int result = 0;
		if (model.size() > 0) {
			for (WorkOrderPlanCostModel dom : model) {
				dom.setWorkPlanId(workPlanId);
				if (dom.getEditFlag().equals("C")) {
					result += workOrderMapper.insertWorkOrderPlanCost(dom);
				} else if (dom.getEditFlag().equals("U")) {
					result += workOrderMapper.updateWorkOrderPlanCost(dom);
				}
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderPlanCost(List<WorkOrderPlanCostModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanCostModel dom : model) {
			result += workOrderMapper.deleteWorkOrderPlanCost(dom);
		}
		return result;
	}
	public WorkOrderPlanWorkSubModel getWorkOrderPlanAllSubs(WorkOrderCriteria defaultParam) throws Exception {
		WorkOrderPlanWorkSubModel subModel = new WorkOrderPlanWorkSubModel();
		subModel.setMaterialList(workOrderMapper.getWorkOrderPlanAllMaterials(defaultParam));
		subModel.setServiceList(workOrderMapper.getWorkOrderPlanAllServices(defaultParam));
		return subModel;
	}
	public List<WorkOrderPlanWorkerModel> getWorkOrderPlanAllWorkers(WorkOrderCriteria defaultParam) throws Exception {
		List<WorkOrderPlanWorkerModel> workList = workOrderMapper.getWorkOrderPlanAllWorkers(defaultParam);
		if (CollectionUtils.isNotEmpty(workList)) {
			for (WorkOrderPlanWorkerModel workerModel : workList) {
				defaultParam.setWorkPlanWorkerId(workerModel.getWorkPlanWorkerId());
				workerModel.setDailyList(workOrderMapper.getWorkOrderPlanDailies(defaultParam));
			}
		}
		return workList;
	}

	public File printWorkOrderWork(WorkOrderCriteria defaultParam) throws Exception {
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
			WorkOrderPlanWorkModel workModel = workOrderMapper.getWorkOrderPlanWorkPrint(defaultParam);

			// --- 데이터 조회 (기존 로직 유지) ---
			List<WorkOrderPlanServiceModel> serviceList = workOrderMapper.getWorkOrderPlanServicesPrint(defaultParam);
			JRDataSource datasourceService = new JRBeanCollectionDataSource(serviceList);

			List<WorkOrderPlanMaterialModel> materialList = workOrderMapper.getWorkOrderPlanMaterialsPrint(defaultParam);
			JRDataSource datasourceMaterial = new JRBeanCollectionDataSource(materialList);

			List<WorkOrderPlanToolModel> toolList = workOrderMapper.getWorkOrderPlanTools(defaultParam);
			JRDataSource datasourceTool = new JRBeanCollectionDataSource(toolList);

			List<WorkOrderPlanWorkerModel> workList = workOrderMapper.getWorkOrderPlanWorkers(defaultParam);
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

			List<WorkOrderPlanWorkModel> mstList = new ArrayList<>();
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

	public File printWorkOrder(WorkOrderCriteria defaultParam, String workPlanId) throws Exception {

	   defaultParam.setWorkPlanId(workPlanId);
	   WorkOrderPlanModel data = workOrderMapper.getWorkOrderPlan(defaultParam);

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

		   List<WorkOrderPlanModel> mstList = new ArrayList<>();
		   mstList.add(data);
		   JRDataSource datasource = new JRBeanCollectionDataSource(mstList);
		   // 작업계획
           List<WorkOrderPlanWorkModel> workList = workOrderMapper.getWorkOrderPlanWorks(defaultParam);
           JRDataSource datasourceWork = new JRBeanCollectionDataSource(workList);
		   // 서비스
		   List<WorkOrderPlanServiceModel> serviceList = workOrderMapper.getWorkOrderPlanServicesPrint(defaultParam);
		   JRDataSource datasourceService = new JRBeanCollectionDataSource(serviceList);
		   // 자재
		   List<WorkOrderPlanMaterialModel> materialList = workOrderMapper.getWorkOrderPlanMaterialsPrint(defaultParam);
		   JRDataSource datasourceMaterial = new JRBeanCollectionDataSource(materialList);
           // 파라미터값
           Map<String, Object> parameters = new HashMap<String, Object>();
           parameters.put("subreport_dir", subReportDir);
           parameters.put("datasourceWork", datasourceWork);
           parameters.put("datasourceService", datasourceService);
           parameters.put("datasourceMaterial", datasourceMaterial);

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

	public File printWorkOrderInstruct(WorkOrderCriteria defaultParam, String workPlanId) throws Exception {
		defaultParam.setWorkPlanId(workPlanId);
		List<WorkOrderPlanModel> data = workOrderMapper.getWorkOrderPlans(defaultParam);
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
					defaultParam2.setApprovalTypeCd("APTC000005");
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
			 List<WorkOrderPlanEquipModel> equips = workOrderMapper.getWorkOrderPlanEquips(defaultParam);
			 JRDataSource equipSource = new JRBeanCollectionDataSource(equips);
				// 작업계획
			 List<WorkOrderPlanWorkModel> plans = workOrderMapper.getWorkOrderPlanWorks(defaultParam);
			 JRDataSource planSource = new JRBeanCollectionDataSource(plans);
			 // 소요자재
			 List<WorkOrderPlanMaterialModel> mtrls = workOrderMapper.getWorkOrderPlanMaterials(defaultParam);
			 JRDataSource mtrlSource = new JRBeanCollectionDataSource(mtrls);
				// 외주서비스
			 List<WorkOrderPlanServiceModel> services = workOrderMapper.getWorkOrderPlanServices(defaultParam);
			 JRDataSource serviceSource = new JRBeanCollectionDataSource(services);
			 // 작업자
			 List<WorkOrderPlanWorkModel> plans2 = workOrderMapper.getWorkOrderPlanWorks2(defaultParam);
			 List<String> days = Methods.getBetweenDates(plans2.get(0).getWorkStartDtMin(), plans2.get(0).getWorkEndDtMax());
				defaultParam.setDays(days);
			 List<WorkOrderPlanWorkerModel> workers = workOrderMapper.getWorkOrderPlanAllWorkers(defaultParam);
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

		   List<WorkOrderPlanModel> mstList = new ArrayList<>();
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

	// 작업계획 S
	public List<WorkOrderResultWorkModel> getWorkOrderResultWorks(WorkOrderCriteria defaultParam) throws Exception {
		return workResultMapper.getWorkOrderResultWorks(defaultParam);
	}
	public WorkOrderResultWorkModel getWorkOrderResultWork(WorkOrderCriteria defaultParam) throws Exception {
		WorkOrderResultWorkModel model = workResultMapper.getWorkOrderResultWork(defaultParam);
		model.setWorkDts(new String[]{model.getWorkStartDt(), model.getWorkEndDt()});

		model.setMaterialList(workResultMapper.getWorkOrderResultMaterials(defaultParam));
		model.setServiceList(workResultMapper.getWorkOrderResultServices(defaultParam));
		model.setToolList(workResultMapper.getWorkOrderResultTools(defaultParam));
		model.setSpareList(workResultMapper.getWorkOrderResultSpares(defaultParam));
		model.setWorkerList(workResultMapper.getWorkOrderResultWorkers(defaultParam));
		if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
			for (WorkOrderResultWorkerModel workerModel : model.getWorkerList()) {
				defaultParam.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
				workerModel.setDailyList(workResultMapper.getWorkOrderResultDailies(defaultParam));
			}
		}
		return model;
	}

	@Transactional
	public String insertWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception {
		model.setWorkStartDt(model.getWorkDts()[0]);
		model.setWorkEndDt(model.getWorkDts()[1]);
		workResultMapper.insertWorkOrderResultWork(model);
		this.subSave2(model);
		this.updateWorkOrderPlanResultDates(model);
		return model.getWorkResultWorkId();
	}
	@Transactional
	public String updateWorkOrderResultWork(WorkOrderResultWorkModel model) throws Exception {
		model.setWorkStartDt(model.getWorkDts()[0]);
		model.setWorkEndDt(model.getWorkDts()[1]);
		workResultMapper.updateWorkOrderResultWork(model);
		this.subSave2(model);
		this.updateWorkOrderPlanResultDates(model);
		return model.getWorkResultWorkId();
	}

	// 정비계획 마스터 테이블에 result 날짜 업데이트 (임시)
	@Transactional
	public void updateWorkOrderPlanResultDates(WorkOrderResultWorkModel model) throws Exception {
		workOrderMapper.updateWorkOrderPlanResultDates(model);
	}

	@Transactional
	public int deleteWorkOrderResultWork(String workResultWorkId) throws Exception {
		WorkOrderResultWorkModel model = new WorkOrderResultWorkModel();
		model.setWorkResultWorkId(workResultWorkId);
		return workResultMapper.deleteWorkOrderResultWork(model);
	}

	public void subSave2(WorkOrderResultWorkModel model) throws Exception {
		if (CollectionUtils.isNotEmpty(model.getMaterialList())) {
			for (WorkOrderResultMaterialModel materialModel : model.getMaterialList()) {
				if ("C".equals(materialModel.getEditFlag())) {
					materialModel.setWorkResultWorkId(model.getWorkResultWorkId());
					workResultMapper.insertWorkOrderResultMaterial(materialModel);
				} else if ("U".equals(materialModel.getEditFlag())) {
					workResultMapper.updateWorkOrderResultMaterial(materialModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteMaterialList())) {
			for (WorkOrderResultMaterialModel materialModel : model.getDeleteMaterialList()) {
				workResultMapper.deleteWorkOrderResultMaterial(materialModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getServiceList())) {
			for (WorkOrderResultServiceModel serviceModel : model.getServiceList()) {
				if ("C".equals(serviceModel.getEditFlag())) {
					serviceModel.setWorkResultWorkId(model.getWorkResultWorkId());
					workResultMapper.insertWorkOrderResultService(serviceModel);
				} else if ("U".equals(serviceModel.getEditFlag())) {
					workResultMapper.updateWorkOrderResultService(serviceModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteServiceList())) {
			for (WorkOrderResultServiceModel serviceModel : model.getDeleteServiceList()) {
				workResultMapper.deleteWorkOrderResultService(serviceModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getToolList())) {
			for (WorkOrderResultToolModel toolModel : model.getToolList()) {
				if ("C".equals(toolModel.getEditFlag())) {
					toolModel.setWorkResultWorkId(model.getWorkResultWorkId());
					workResultMapper.insertWorkOrderResultTool(toolModel);
				} else if ("U".equals(toolModel.getEditFlag())) {
					workResultMapper.updateWorkOrderResultTool(toolModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteToolList())) {
			for (WorkOrderResultToolModel toolModel : model.getDeleteToolList()) {
				workResultMapper.deleteWorkOrderResultTool(toolModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getSpareList())) {
			for (WorkOrderResultSpareModel spareModel : model.getSpareList()) {
				if ("C".equals(spareModel.getEditFlag())) {
					spareModel.setWorkResultWorkId(model.getWorkResultWorkId());
					workResultMapper.insertWorkOrderResultSpare(spareModel);
				} else if ("U".equals(spareModel.getEditFlag())) {
					workResultMapper.updateWorkOrderResultSpare(spareModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteSpareList())) {
			for (WorkOrderResultSpareModel spareModel : model.getDeleteSpareList()) {
				workResultMapper.deleteWorkOrderResultSpare(spareModel);
			}
		}
		if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
			for (WorkOrderResultWorkerModel workerModel : model.getWorkerList()) {
				if ("C".equals(workerModel.getEditFlag())) {
					workerModel.setWorkResultWorkId(model.getWorkResultWorkId());
					workResultMapper.insertWorkOrderResultWorker(workerModel);
				} else if ("U".equals(workerModel.getEditFlag())) {
					workResultMapper.updateWorkOrderResultWorker(workerModel);
				}
				if (CollectionUtils.isNotEmpty(workerModel.getDailyList())) {
					workResultMapper.deleteWorkOrderResultDailies(workerModel.getWorkResultWorkerId());
					for (WorkOrderResultWorkerDailyModel dailyModel : workerModel.getDailyList()) {
						dailyModel.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
						dailyModel.setWorkResultWorkId(model.getWorkResultWorkId());
						dailyModel.setWorkPlanId(model.getWorkPlanId());
						workResultMapper.insertWorkOrderResultDaily(dailyModel);
					}
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteWorkerList())) {
			for (WorkOrderResultWorkerModel workerModel : model.getDeleteWorkerList()) {
				workResultMapper.deleteWorkOrderResultDailies(workerModel.getWorkResultWorkerId());
				workResultMapper.deleteWorkOrderResultWorker(workerModel);
			}
		}
	}

	public WorkOrderResultBreakdownModel getPrevBreakdownDate(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getPrevBreakdownDate(defaultParam);
	}

	// 작업결과 고장정보
	public WorkOrderResultBreakdownModel getWorkOrderResultBreakdown(WorkOrderCriteria defaultParam) throws Exception {
		WorkOrderResultBreakdownModel model = workOrderMapper.getWorkOrderResultBreakdown(defaultParam);
		if (model != null) {
			defaultParam.setWorkResultBreakdownId(model.getWorkResultBreakdownId());
			model.setActionList(workOrderMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "ACTION"));
			model.setCauseList(workOrderMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "CAUSE"));
			model.setPhenomenonList(workOrderMapper.getWorkOrderResultBreakdownCodes(defaultParam.getWorkResultBreakdownId(), "PHENOMENON"));
			model.setActions(new String[] {});
			model.setCauses(new String[] {});
			model.setPhenomenons(new String[] {});
			return model;
		} else {
			WorkOrderResultBreakdownModel modelsave = new WorkOrderResultBreakdownModel();
			modelsave.setRegUserId(defaultParam.getUserId());
			modelsave.setEquipmentCd(defaultParam.getEquipmentCd());
			modelsave.setWorkPlanId(defaultParam.getWorkPlanId());
			modelsave.setBreakdownFlag("N");
			workOrderMapper.insertWorkOrderResultBreakdown(modelsave);
			return modelsave;
		}
	}
	@Transactional
	public int insertWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception {
		int result = workOrderMapper.insertWorkOrderResultBreakdown(model);
		for(WorkOrderResultBreakdownCodeModel dom: model.getActionList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		for(WorkOrderResultBreakdownCodeModel dom: model.getCauseList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		for(WorkOrderResultBreakdownCodeModel dom: model.getPhenomenonList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		return result;
	}
	@Transactional
	public int updateWorkOrderResultBreakdown(WorkOrderResultBreakdownModel model) throws Exception {
		int result = workOrderMapper.updateWorkOrderResultBreakdown(model);
		workOrderMapper.deleteWorkOrderResultBreakdownCode(model);
		for(WorkOrderResultBreakdownCodeModel dom: model.getActionList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		for(WorkOrderResultBreakdownCodeModel dom: model.getCauseList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		for(WorkOrderResultBreakdownCodeModel dom: model.getPhenomenonList()) {
			workOrderMapper.insertWorkOrderResultBreakdownCode(dom);
		}
		return result;
	}

	public WorkOrderResultWorkDailyModel getWorkOrderResultWorkDaily(WorkOrderCriteria defaultParam) throws Exception {
		WorkOrderResultWorkDailyModel model = workResultMapper.getWorkOrderResultWorkDaily(defaultParam);
		model.setWorkerList(workResultMapper.getWorkOrderResultWorkerAndDaily(defaultParam));
		return model;
	}
	@Transactional
	public WorkOrderResultWorkDailyModel insertWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception {
		workResultMapper.insertWorkOrderResultWorkDaily(model);
		for (WorkOrderResultWorkerModel workerModel : model.getWorkerList()) {
			WorkOrderResultWorkerDailyModel dailyModel = new WorkOrderResultWorkerDailyModel();
			dailyModel.setWorkDate(model.getWorkDt());
			dailyModel.setWorkTime(workerModel.getWorkTime());
			dailyModel.setWorkPlanId(workerModel.getWorkPlanId());
			dailyModel.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
			dailyModel.setWorkResultDailyId(workerModel.getWorkResultDailyId());
			dailyModel.setWorkResultWorkId(workerModel.getWorkResultWorkId());


			if ("C".equals(workerModel.getEditFlag())) {
				workResultMapper.insertWorkOrderResultDaily(dailyModel);
			} else if ("U".equals(workerModel.getEditFlag())) {
				workResultMapper.updateWorkOrderResultDaily(dailyModel);
			}
		}

		return model;
	}
	@Transactional
	public WorkOrderResultWorkDailyModel updateWorkOrderResultWorkDaily(WorkOrderResultWorkDailyModel model) throws Exception {
		if ("WDRC999999".equals(model.getWorkEndFlag())) { // 작업삭제 시
			workResultMapper.insertWorkOrderResultWorkDaily(model);
		} else {
			workResultMapper.updateWorkOrderResultWorkDaily(model);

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
						workResultMapper.insertWorkOrderResultDaily(dailyModel);
					} else if ("U".equals(workerModel.getEditFlag())) {
						workResultMapper.updateWorkOrderResultDaily(dailyModel);
					}
				}
			}

		}
		return model;
	}
	public List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers(WorkOrderCriteria defaultParam) throws Exception {
		List<WorkOrderResultWorkerModel> workList = workResultMapper.getWorkOrderResultAllWorkers(defaultParam);
		if (CollectionUtils.isNotEmpty(workList)) {
			for (WorkOrderResultWorkerModel workerModel : workList) {
				defaultParam.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
				workerModel.setDailyList(workResultMapper.getWorkOrderResultDailies(defaultParam));
			}
		}
		return workList;
	}
	public List<WorkOrderResultWorkerModel> getWorkOrderResultAllWorkers2(WorkOrderCriteria defaultParam) throws Exception {
		List<WorkOrderResultWorkerModel> workList = workResultMapper.getWorkOrderResultAllWorkers2(defaultParam);
		if (CollectionUtils.isNotEmpty(workList)) {
			for (WorkOrderResultWorkerModel workerModel : workList) {
				defaultParam.setWorkResultWorkerId(workerModel.getWorkResultWorkerId());
				workerModel.setDailyList(workResultMapper.getWorkOrderResultDailies(defaultParam));
			}
		}
		return workList;
	}

	public List<WorkOrderResultMaintanenceCostModel> getWorkOrderResultMaintanenceCosts(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultMaintanenceCosts(defaultParam);
	}
	public WorkOrderResultWorkSubModel getWorkOrderResultAllSubs(WorkOrderCriteria defaultParam) throws Exception {
		WorkOrderResultWorkSubModel subModel = new WorkOrderResultWorkSubModel();
		subModel.setMaterialList(workResultMapper.getWorkOrderResultAllMaterials(defaultParam));
		subModel.setServiceList(workResultMapper.getWorkOrderResultAllServices(defaultParam));
		return subModel;
	}
}
