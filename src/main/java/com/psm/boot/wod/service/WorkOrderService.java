package com.psm.boot.wod.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.mdm.controller.SwsCriteria;
import com.psm.boot.mdm.mapper.SwsMapper;
import com.psm.boot.mdm.model.SwsMaterialModel;
import com.psm.boot.mdm.model.SwsServiceModel;
import com.psm.boot.mdm.model.SwsStepModel;
import com.psm.boot.mdm.model.SwsToolModel;
import com.psm.boot.mdm.model.SwsWorkerModel;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.mapper.WorkOrderMapper;
import com.psm.boot.wod.model.WorkOrderPlanAllModel;
import com.psm.boot.wod.model.WorkOrderPlanCalendarModel;
import com.psm.boot.wod.model.WorkOrderPlanCopyModel;
import com.psm.boot.wod.model.WorkOrderPlanMaterialModel;
import com.psm.boot.wod.model.WorkOrderPlanModel;
import com.psm.boot.wod.model.WorkOrderPlanServiceModel;
import com.psm.boot.wod.model.WorkOrderPlanStepModel;
import com.psm.boot.wod.model.WorkOrderPlanSwpModel;
import com.psm.boot.wod.model.WorkOrderPlanToolModel;
import com.psm.boot.wod.model.WorkOrderPlanWorkerModel;
import com.psm.boot.wod.model.WorkOrderPlanWorkerSwsModel;
import com.psm.boot.wod.model.WorkOrderResultMaterialModel;
import com.psm.boot.wod.model.WorkOrderResultModel;
import com.psm.boot.wod.model.WorkOrderResultServiceModel;
import com.psm.boot.wod.model.WorkOrderResultToolModel;
import com.psm.boot.wod.model.WorkOrderResultWorkerModel;

@Service
public class WorkOrderService {
	@Autowired
	private WorkOrderMapper workOrderMapper;
	@Autowired
	private SwsMapper swsMapper;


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
		workOrderMapper.updateWorkOrderPlanCancel(model);
	}	
	// 작업계획
    public List<WorkOrderPlanModel> getWorkOrderPlans(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlans(defaultParam);
    }
    public List<WorkOrderPlanCalendarModel> getWorkOrderPlansCalendar(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlansCalendar(defaultParam);
    }
    public WorkOrderPlanModel getWorkOrderPlan(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlan(defaultParam);
    }
	@Transactional
	public void insertWorkOrderPlan(WorkOrderPlanModel model) throws Exception {
		workOrderMapper.insertWorkOrderPlan(model);
	}	
	@Transactional
	public void updateWorkOrderPlan(WorkOrderPlanModel model) throws Exception {
		workOrderMapper.updateWorkOrderPlan(model);
	}	
	@Transactional
	public int deleteWorkOrderPlan(String workPlanId) throws Exception {
		WorkOrderPlanModel model = new WorkOrderPlanModel();
		model.setWorkPlanId(workPlanId);
		workOrderMapper.deleteWorkOrderPlanAll(model);
		return workOrderMapper.deleteWorkOrderPlan(model);
	}

	// 작업계획 작업관련계획
    public WorkOrderPlanAllModel getWorkOrderPlanAlls(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderPlanAllModel model = new WorkOrderPlanAllModel();
    	model.setWorkPlanId(defaultParam.getWorkPlanId());
    	model.setWorkOrderPlanSteps(workOrderMapper.getWorkOrderPlanSteps(defaultParam));
    	model.setWorkOrderPlanWorkers(workOrderMapper.getWorkOrderPlanWorkers(defaultParam));
    	model.setWorkOrderPlanMaterials(workOrderMapper.getWorkOrderPlanMaterials(defaultParam));
    	model.setWorkOrderPlanServices(workOrderMapper.getWorkOrderPlanServices(defaultParam));
    	model.setWorkOrderPlanTools(workOrderMapper.getWorkOrderPlanTools(defaultParam));
    	model.setWorkOrderPlanWorkerSwss(workOrderMapper.getWorkOrderPlanWorkerSwss(defaultParam));
		return model;
    }
	@Transactional
	public int saveWorkOrderPlanAll(WorkOrderPlanAllModel model) throws Exception {
		int result = 0;
		result += insertWorkOrderPlanStep(model.getWorkOrderPlanSteps());
		result += insertWorkOrderPlanMaterial(model.getWorkOrderPlanMaterials());
		result += insertWorkOrderPlanService(model.getWorkOrderPlanServices());
		result += insertWorkOrderPlanWorker(model.getWorkOrderPlanWorkers());
		result += insertWorkOrderPlanTool(model.getWorkOrderPlanTools());
		return result;
	}	
	@Transactional
	public int saveWorkOrderPlanAllStandard(WorkOrderPlanModel model) throws Exception {
		int result = 0;
		workOrderMapper.deleteWorkOrderPlanAll(model);
		// 작업단계 저장
		SwsCriteria defaultParamStep = new SwsCriteria();
		defaultParamStep.setMdmSwsId(model.getMdmSwsId());
	    List<SwsStepModel> _modelStep = swsMapper.getSwsSteps(defaultParamStep);
		for (SwsStepModel _domStep : _modelStep) {
			WorkOrderPlanStepModel _dataStep = new WorkOrderPlanStepModel();
			_dataStep.setWorkPlanId(model.getWorkPlanId());
			_dataStep.setMdmSwsStepName(_domStep.getMdmSwsStepName());
			_dataStep.setTermTm(_domStep.getTermTm());
			_dataStep.setSortOrder(_domStep.getSortOrder());
			_dataStep.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanStep(_dataStep);
		}
		// 작업자재 저장
		SwsCriteria defaultParamMaterial = new SwsCriteria();
		defaultParamMaterial.setMdmSwsId(model.getMdmSwsId());
	    List<SwsMaterialModel> _modelMaterial = swsMapper.getSwsMaterials(defaultParamMaterial);
		for (SwsMaterialModel _domMaterial : _modelMaterial) {
			WorkOrderPlanMaterialModel _dataMaterial = new WorkOrderPlanMaterialModel();
			_dataMaterial.setWorkPlanId(model.getWorkPlanId());
			_dataMaterial.setMaterialCd(_domMaterial.getMaterialCd());
			_dataMaterial.setMaterialDesc(_domMaterial.getMaterialDesc());
			_dataMaterial.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanMaterial(_dataMaterial);
		}
		// 작업용역 저장
		SwsCriteria defaultParamService = new SwsCriteria();
		defaultParamService.setMdmSwsId(model.getMdmSwsId());
	    List<SwsServiceModel> _modelService = swsMapper.getSwsServices(defaultParamService);
		for (SwsServiceModel _domService : _modelService) {
			WorkOrderPlanServiceModel _dataService = new WorkOrderPlanServiceModel();
			_dataService.setWorkPlanId(model.getWorkPlanId());
			_dataService.setVendorCd(_domService.getMdmSwsVendorCd());
			_dataService.setWorkContents(_domService.getWorkContents());
			_dataService.setManCnt(_domService.getManCnt());
			_dataService.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanService(_dataService);
		}
		// 작업공구 저장
		SwsCriteria defaultParamTool = new SwsCriteria();
		defaultParamTool.setMdmSwsId(model.getMdmSwsId());
	    List<SwsToolModel> _modelTool = swsMapper.getSwsTools(defaultParamTool);
		for (SwsToolModel _domTool : _modelTool) {
			WorkOrderPlanToolModel _dataTool = new WorkOrderPlanToolModel();
			_dataTool.setWorkPlanId(model.getWorkPlanId());
			_dataTool.setToolName(_domTool.getToolName());
			_dataTool.setToolCnt(_domTool.getToolCnt());
			_dataTool.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanTool(_dataTool);
		}
		// 작업자 자격
		SwsCriteria defaultParamWorker = new SwsCriteria();
		defaultParamWorker.setMdmSwsId(model.getMdmSwsId());
	    List<SwsWorkerModel> _modelWorker = swsMapper.getSwsWorkers(defaultParamWorker);
		for (SwsWorkerModel _domWorker : _modelWorker) {
			WorkOrderPlanWorkerSwsModel _dataWorkerSws = new WorkOrderPlanWorkerSwsModel();
			_dataWorkerSws.setWorkPlanId(model.getWorkPlanId());
			_dataWorkerSws.setJobKindCd(_domWorker.getJobKindCd());
			_dataWorkerSws.setJobKindGradeCd(_domWorker.getJobKindGradeCd());
			_dataWorkerSws.setTermTm(_domWorker.getTermTm());
			_dataWorkerSws.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanWorkerSws(_dataWorkerSws);
		}
		return result;
	}	
	// 작업계획 작업단계
    public List<WorkOrderPlanStepModel> getWorkOrderPlanSteps(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlanSteps(defaultParam);
    }
	public int insertWorkOrderPlanStep(List<WorkOrderPlanStepModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanStepModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderPlanStep(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderPlanStep(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderPlanStep(List<WorkOrderPlanStepModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanStepModel dom : model) {
			result += workOrderMapper.deleteWorkOrderPlanStep(dom);
		}
		return result;
	}
	
	// 작업계획 작업자재
    public List<WorkOrderPlanMaterialModel> getWorkOrderPlanMaterials(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlanMaterials(defaultParam);
    }
	public int insertWorkOrderPlanMaterial(List<WorkOrderPlanMaterialModel> model) throws Exception {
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
	public int insertWorkOrderPlanService(List<WorkOrderPlanServiceModel> model) throws Exception {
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
	
	// 작업계획 작업자
    public List<WorkOrderPlanWorkerModel> getWorkOrderPlanWorkers(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlanWorkers(defaultParam);
    }
	public int insertWorkOrderPlanWorker(List<WorkOrderPlanWorkerModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanWorkerModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderPlanWorker(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderPlanWorker(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderPlanWorker(List<WorkOrderPlanWorkerModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanWorkerModel dom : model) {
			result += workOrderMapper.deleteWorkOrderPlanWorker(dom);
		}
		return result;
	}
	
	// 작업계획 공구
    public List<WorkOrderPlanToolModel> getWorkOrderPlanTools(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderPlanTools(defaultParam);
    }
	public int insertWorkOrderPlanTool(List<WorkOrderPlanToolModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanToolModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderPlanTool(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderPlanTool(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderPlanTool(List<WorkOrderPlanToolModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanToolModel dom : model) {
			result += workOrderMapper.deleteWorkOrderPlanTool(dom);
		}
		return result;
	}

	// 작업결과
    public WorkOrderResultModel getWorkOrderResult(WorkOrderCriteria defaultParam) throws Exception {
    	WorkOrderResultModel model = workOrderMapper.getWorkOrderResult(defaultParam);
    	model.setWorkOrderResultWorkers(workOrderMapper.getWorkOrderResultWorkers(defaultParam));
    	model.setWorkOrderResultMaterials(workOrderMapper.getWorkOrderResultMaterials(defaultParam));
    	model.setWorkOrderResultServices(workOrderMapper.getWorkOrderResultServices(defaultParam));
    	model.setWorkOrderResultTools(workOrderMapper.getWorkOrderResultTools(defaultParam));
		return model;
    }	
	@Transactional
	public void insertWorkOrderResult(WorkOrderResultModel model) throws Exception {
		workOrderMapper.insertWorkOrderResult(model);
		insertWorkOrderResultMaterial(model.getWorkOrderResultMaterials());
		insertWorkOrderResultService(model.getWorkOrderResultServices());
		insertWorkOrderResultWorker(model.getWorkOrderResultWorkers());
		insertWorkOrderResultTool(model.getWorkOrderResultTools());
	}	
	@Transactional
	public void updateWorkOrderResult(WorkOrderResultModel model) throws Exception {
		workOrderMapper.updateWorkOrderResult(model);
		workOrderMapper.updateWorkOrderResultEquipStatus(model);
		insertWorkOrderResultMaterial(model.getWorkOrderResultMaterials());
		insertWorkOrderResultService(model.getWorkOrderResultServices());
		insertWorkOrderResultWorker(model.getWorkOrderResultWorkers());
		insertWorkOrderResultTool(model.getWorkOrderResultTools());
	}	
	@Transactional
	public int deleteWorkOrderResult(String workPlanId) throws Exception {
		WorkOrderResultModel model = new WorkOrderResultModel();
		model.setWorkPlanId(workPlanId);
		return workOrderMapper.deleteWorkOrderResult(model);
	}
	
	// 작업결과 작업자재
    public List<WorkOrderResultMaterialModel> getWorkOrderResultMaterials(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultMaterials(defaultParam);
    }
	public int insertWorkOrderResultMaterial(List<WorkOrderResultMaterialModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultMaterialModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderResultMaterial(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderResultMaterial(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderResultMaterial(List<WorkOrderResultMaterialModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultMaterialModel dom : model) {
			result += workOrderMapper.deleteWorkOrderResultMaterial(dom);
		}
		return result;
	}
	
	// 작업결과 작업자재
    public List<WorkOrderResultServiceModel> getWorkOrderResultServices(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultServices(defaultParam);
    }
	public int insertWorkOrderResultService(List<WorkOrderResultServiceModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultServiceModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderResultService(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderResultService(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderResultService(List<WorkOrderResultServiceModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultServiceModel dom : model) {
			result += workOrderMapper.deleteWorkOrderResultService(dom);
		}
		return result;
	}
	
	// 작업결과 작업자
    public List<WorkOrderResultWorkerModel> getWorkOrderResultWorkers(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultWorkers(defaultParam);
    }
	public int insertWorkOrderResultWorker(List<WorkOrderResultWorkerModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultWorkerModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderResultWorker(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderResultWorker(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderResultWorker(List<WorkOrderResultWorkerModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultWorkerModel dom : model) {
			result += workOrderMapper.deleteWorkOrderResultWorker(dom);
		}
		return result;
	}
	
	// 작업결과 공구
    public List<WorkOrderResultToolModel> getWorkOrderResultTools(WorkOrderCriteria defaultParam) throws Exception {
		return workOrderMapper.getWorkOrderResultTools(defaultParam);
    }
	public int insertWorkOrderResultTool(List<WorkOrderResultToolModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultToolModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderResultTool(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += workOrderMapper.updateWorkOrderResultTool(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderResultTool(List<WorkOrderResultToolModel> model) throws Exception {
		int result = 0;
		for (WorkOrderResultToolModel dom : model) {
			result += workOrderMapper.deleteWorkOrderResultTool(dom);
		}
		return result;
	}

	@Transactional
	public int insertWorkOrderPlanSwp(List<WorkOrderPlanSwpModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanSwpModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += workOrderMapper.insertWorkOrderPlanSwp(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteWorkOrderPlanSwp(List<WorkOrderPlanSwpModel> model) throws Exception {
		int result = 0;
		for (WorkOrderPlanSwpModel dom : model) {
			result += workOrderMapper.deleteWorkOrderPlanSwp(dom);
		}
		return result;
	}

	@Transactional
	public void saveWorkOrderPlanCopy(WorkOrderPlanCopyModel model) throws Exception {
		workOrderMapper.saveWorkOrderPlanMstByCopy(model);
		workOrderMapper.saveWorkOrderPlanStepByCopy(model);
		workOrderMapper.saveWorkOrderPlanMaterialByCopy(model);
		workOrderMapper.saveWorkOrderPlanServiceByCopy(model);
		workOrderMapper.saveWorkOrderPlanWorkerByCopy(model);
		workOrderMapper.saveWorkOrderPlanToolByCopy(model);
	}
	@Transactional
	public int saveWorkOrderPlanAllOther(WorkOrderPlanModel model) throws Exception {
		int result = 0;
		workOrderMapper.deleteWorkOrderPlanAll(model);
		// 작업단계 저장
		WorkOrderCriteria defaultParamStep = new WorkOrderCriteria();
		defaultParamStep.setWorkPlanId(model.getOtherWorkPlanId());
	    List<WorkOrderPlanStepModel> _modelStep = workOrderMapper.getWorkOrderPlanSteps(defaultParamStep);
		for (WorkOrderPlanStepModel _domStep : _modelStep) {
			_domStep.setWorkPlanId(model.getWorkPlanId());
			_domStep.setMdmSwsStepName(_domStep.getMdmSwsStepName());
			_domStep.setTermTm(_domStep.getTermTm());
			_domStep.setSortOrder(_domStep.getSortOrder());
			_domStep.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanStep(_domStep);
		}
		// 작업자재 저장
		WorkOrderCriteria defaultParamMaterial = new WorkOrderCriteria();
		defaultParamMaterial.setWorkPlanId(model.getOtherWorkPlanId());
	    List<WorkOrderPlanMaterialModel> _modelMaterial = workOrderMapper.getWorkOrderPlanMaterials(defaultParamMaterial);
		for (WorkOrderPlanMaterialModel _domMaterial : _modelMaterial) {
			_domMaterial.setWorkPlanId(model.getWorkPlanId());
			_domMaterial.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanMaterial(_domMaterial);
		}
		// 작업용역 저장
		WorkOrderCriteria defaultParamService = new WorkOrderCriteria();
		defaultParamService.setWorkPlanId(model.getOtherWorkPlanId());
	    List<WorkOrderPlanServiceModel> _modelService = workOrderMapper.getWorkOrderPlanServices(defaultParamService);
		for (WorkOrderPlanServiceModel _domService : _modelService) {
			_domService.setWorkPlanId(model.getWorkPlanId());
			_domService.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanService(_domService);
		}
		// 작업공구 저장
		WorkOrderCriteria defaultParamTool = new WorkOrderCriteria();
		defaultParamTool.setWorkPlanId(model.getOtherWorkPlanId());
	    List<WorkOrderPlanToolModel> _modelTool = workOrderMapper.getWorkOrderPlanTools(defaultParamTool);
		for (WorkOrderPlanToolModel _domTool : _modelTool) {
			_domTool.setWorkPlanId(model.getWorkPlanId());
			_domTool.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanTool(_domTool);
		}
		// 작업자 자격
		WorkOrderCriteria defaultParamWorker = new WorkOrderCriteria();
		defaultParamWorker.setWorkPlanId(model.getOtherWorkPlanId());
	    List<WorkOrderPlanWorkerModel> _modelWorker = workOrderMapper.getWorkOrderPlanWorkers(defaultParamWorker);
		for (WorkOrderPlanWorkerModel _domWorker : _modelWorker) {
			_domWorker.setWorkPlanId(model.getWorkPlanId());
			_domWorker.setRegUserId(model.getRegUserId());
			result += workOrderMapper.insertWorkOrderPlanWorker(_domWorker);
		}
		return result;
	}	
}
