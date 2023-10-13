package com.psm.boot.mdm.service;

import java.util.List;

import com.aspose.cad.internal.B.S;
import com.psm.boot.mdm.model.*;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.model.*;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.CommService;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.mdm.controller.SwsCriteria;
import com.psm.boot.mdm.mapper.SwsMapper;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SwsService {
	@Autowired
	private SwsMapper swsMapper;
	@Autowired
	private CommService commService;
	@Autowired
	private UploadService uploadService;
	
	// 안전작업표준
    public List<SwsModel> getSwss(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwss(defaultParam);
    }
    public List<SwsModel> getSwsRevs(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsRevs(defaultParam);
    }
    public SwsModel getSws(SwsCriteria defaultParam) throws Exception {
		SwsModel swsModel = swsMapper.getSws(defaultParam);
		swsModel.setCostList(swsMapper.getSwsCosts(defaultParam));
		swsModel.setWorkList(swsMapper.getSwsWorks(defaultParam));
		return swsModel;
    }
	@Transactional
	public void insertSws(SwsModel model) throws Exception {
		if (model.getSysRevision() == 1) {
			model.setRevisionNum(commService.getRevisoinNum(""));
		}
		String _preMdmSwsId = model.getMdmSwsId();
		swsMapper.insertSws(model);

		// 개정일 경우 작업단계등을 개정데이터로 생성
		if (model.getRevisionFlag().equals("Y")) {
			SwsCriteria defaultParam = new SwsCriteria();
			defaultParam.setMdmSwsId(_preMdmSwsId);
			// 관련설비 저장
		    List<SwsEquipmentModel> _model1 = swsMapper.getSwsEquipments(defaultParam);
			if (CollectionUtils.isNotEmpty(_model1)) {
				for (SwsEquipmentModel _dom1 : _model1) {
					_dom1.setMdmSwsId(model.getMdmSwsId());
					_dom1.setRegUserId(model.getRegUserId());
					swsMapper.insertSwsEquipment(_dom1);
				}
			}
			// 관련 코스트센터 저장
//		    List<SwsCostModel> _model2 = swsMapper.getSwsCosts(defaultParam);
			if (CollectionUtils.isNotEmpty(model.getCostList())) {
				for (SwsCostModel _dom2 : model.getCostList()) {
					_dom2.setMdmSwsId(model.getMdmSwsId());
					_dom2.setRegUserId(model.getRegUserId());
					swsMapper.insertSwsCost(_dom2);
				}
			}
			// 작업계획
			List<SwsWorkModel> _model3 = swsMapper.getSwsWorks(defaultParam);
			if (CollectionUtils.isNotEmpty(_model3)) {
				for (SwsWorkModel _dom3 : _model3) {
					_dom3.setMdmSwsId(model.getMdmSwsId());
					_dom3.setRegUserId(model.getRegUserId());

					String _preMdmSwsWorkId = _dom3.getMdmSwsWorkId();

					swsMapper.insertSwsWork(_dom3);

					defaultParam.setMdmSwsWorkId(_preMdmSwsWorkId);
					// 작업자
					List<SwsWorkerModel> _subModel0 = swsMapper.getSwsWorkers(defaultParam);
					if (CollectionUtils.isNotEmpty(_subModel0)) {
						for (SwsWorkerModel _subDom0 : _subModel0) {
							_subDom0.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
							swsMapper.insertSwsWorker(_subDom0);
						}
					}
					// 서비스
					List<SwsServiceModel> _subModel1 = swsMapper.getSwsServices(defaultParam);
					if (CollectionUtils.isNotEmpty(_subModel1)) {
						for (SwsServiceModel _subDom1 : _subModel1) {
							_subDom1.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
							swsMapper.insertSwsService(_subDom1);
						}
					}
					// 자재
					List<SwsMaterialModel> _subModel2 = swsMapper.getSwsMaterials(defaultParam);
					if (CollectionUtils.isNotEmpty(_subModel2)) {
						for (SwsMaterialModel _subDom2 : _subModel2) {
							_subDom2.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
							swsMapper.insertSwsMaterial(_subDom2);
						}
					}
					// 공구비
					List<SwsToolModel> _subModel3 = swsMapper.getSwsTools(defaultParam);
					if (CollectionUtils.isNotEmpty(_subModel3)) {
						for (SwsToolModel _subDom3 : _subModel3) {
							_subDom3.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
							swsMapper.insertSwsTool(_subDom3);
						}
					}
				}
			}
		} else {
			if (CollectionUtils.isNotEmpty(model.getEquipList())) {
				for (SwsEquipmentModel equipmentModel : model.getEquipList()) {
					equipmentModel.setMdmSwsId(model.getMdmSwsId());
					equipmentModel.setRegUserId(model.getRegUserId());
					equipmentModel.setMdmSwsId(model.getMdmSwsId());
					swsMapper.insertSwsEquipment(equipmentModel);
				}
			}
			if (CollectionUtils.isNotEmpty(model.getCostList())) {
				for (SwsCostModel costModel : model.getCostList()) {
					costModel.setMdmSwsId(model.getMdmSwsId());
					costModel.setRegUserId(model.getRegUserId());
					costModel.setMdmSwsId(model.getMdmSwsId());
					swsMapper.insertSwsCost(costModel);
				}
			}
		}
	}
	@Transactional
	public void updateSws(SwsModel model) throws Exception {
		swsMapper.updateSws(model);
		saveCost(model.getMdmSwsId(),model.getCostList());
	}

	public SwsModel getSwsCopy(SwsCriteria defaultParam) throws Exception {
		SwsModel model = swsMapper.getSws(defaultParam);
		model.setEquipList(swsMapper.getSwsEquipments(defaultParam));
		model.setCostList(swsMapper.getSwsCosts(defaultParam));
		model.setWorkList(swsMapper.getSwsWorks(defaultParam));

		if (CollectionUtils.isNotEmpty(model.getWorkList())) {
			for (SwsWorkModel workModel : model.getWorkList()) {
				defaultParam.setMdmSwsWorkId(workModel.getMdmSwsWorkId());
				workModel.setMaterialList(swsMapper.getSwsMaterials(defaultParam));
				workModel.setServiceList(swsMapper.getSwsServices(defaultParam));
				workModel.setToolList(swsMapper.getSwsTools(defaultParam));
				workModel.setWorkerList(swsMapper.getSwsWorkers(defaultParam));
			}
		}
		return model;
	 }
	@Transactional
	public void copySws(SwsModel model) throws Exception {
		model.setRevisionNum(commService.getRevisoinNum(""));
		swsMapper.insertSws(model);
		SwsCriteria defaultParam = new SwsCriteria();
		defaultParam.setMdmSwsId(model.getMdmSwsId());
		// 관련설비 저장
		if (CollectionUtils.isNotEmpty(model.getEquipList())) {
			for (SwsEquipmentModel _dom1 : model.getEquipList()) {
				_dom1.setMdmSwsId(model.getMdmSwsId());
				_dom1.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsEquipment(_dom1);
			}
		}
		// 관련 코스트센터 저장
		if (CollectionUtils.isNotEmpty(model.getCostList())) {
			for (SwsCostModel _dom2 : model.getCostList()) {
				_dom2.setMdmSwsId(model.getMdmSwsId());
				_dom2.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsCost(_dom2);
			}
		}
		// 작업계획
		if (CollectionUtils.isNotEmpty(model.getWorkList())) {
			for (SwsWorkModel _dom3 : model.getWorkList()) {
				_dom3.setMdmSwsId(model.getMdmSwsId());
				_dom3.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsWork(_dom3);
				defaultParam.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
				// 작업자
				if (CollectionUtils.isNotEmpty(_dom3.getWorkerList())) {
					for (SwsWorkerModel _subDom0 : _dom3.getWorkerList()) {
						_subDom0.setMdmSwsId(model.getMdmSwsId());
						_subDom0.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
						swsMapper.insertSwsWorker(_subDom0);
					}
				}
				// 서비스
				if (CollectionUtils.isNotEmpty(_dom3.getServiceList())) {
					for (SwsServiceModel _subDom1 : _dom3.getServiceList()) {
						_subDom1.setMdmSwsId(model.getMdmSwsId());
						_subDom1.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
						swsMapper.insertSwsService(_subDom1);
					}
				}
				// 자재
				if (CollectionUtils.isNotEmpty(_dom3.getMaterialList())) {
					for (SwsMaterialModel _subDom2 : _dom3.getMaterialList()) {
						_subDom2.setMdmSwsId(model.getMdmSwsId());
						_subDom2.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
						swsMapper.insertSwsMaterial(_subDom2);
					}
				}
				// 공구비
				if (CollectionUtils.isNotEmpty(_dom3.getToolList())) {
					for (SwsToolModel _subDom3 : _dom3.getToolList()) {
						_subDom3.setMdmSwsId(model.getMdmSwsId());
						_subDom3.setMdmSwsWorkId(_dom3.getMdmSwsWorkId());
						swsMapper.insertSwsTool(_subDom3);
					}
				}
			}
		}
	}
	public int saveCost(String mdmSwsId, List<SwsCostModel> model) throws Exception {
		int result = 0;
		if (model.size() > 0) {
			for (SwsCostModel dom : model) {
				dom.setMdmSwsId(mdmSwsId);
				if ("C".equals(dom.getEditFlag())) {
					result += swsMapper.insertSwsCost(dom);
				} else if ("U".equals(dom.getEditFlag())) {
					result += swsMapper.updateSwsCost(dom);
				}
			}
		}
		return result;
	}
	@Transactional
	public int deleteSws(String mdmSwsId) throws Exception {
		SwsModel model = new SwsModel();
		model.setMdmSwsId(mdmSwsId);
		return swsMapper.deleteSws(model);
	}

	// 안전작업표준 작업계획
    public List<SwsWorkModel> getSwsWorks(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsWorks(defaultParam);
    }
    public SwsWorkModel getSwsWork(SwsCriteria defaultParam) throws Exception {
		SwsWorkModel workModel = swsMapper.getSwsWork(defaultParam);
		workModel.setMaterialList(swsMapper.getSwsMaterials(defaultParam));
		workModel.setServiceList(swsMapper.getSwsServices(defaultParam));
		workModel.setWorkerList(swsMapper.getSwsWorkers(defaultParam));
		workModel.setToolList(swsMapper.getSwsTools(defaultParam));
		return workModel;
    }
	@Transactional
	public String insertSwpWork(SwsWorkModel model) throws Exception {
		swsMapper.insertSwsWork(model);
		this.subSave(model);
		return model.getMdmSwsWorkId();
	}
	@Transactional
	public String updateSwpWork(SwsWorkModel model) throws Exception {
		swsMapper.updateSwsWork(model);
		this.subSave(model);
		return model.getMdmSwsWorkId();
	}
	@Transactional
	public void subSave(SwsWorkModel model) throws Exception {
		// 자재
		if (CollectionUtils.isNotEmpty(model.getMaterialList())) {
			for (SwsMaterialModel materialModel : model.getMaterialList()) {
				materialModel.setMdmSwsWorkId(model.getMdmSwsWorkId());
				if ("C".equals(materialModel.getEditFlag())) {
					swsMapper.insertSwsMaterial(materialModel);
				} else if ("U".equals(materialModel.getEditFlag())) {
					swsMapper.updateSwsMaterial(materialModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteMaterialList())) {
			for (SwsMaterialModel materialModel : model.getDeleteMaterialList()) {
				swsMapper.deleteSwsMaterial(materialModel);
			}
		}
		// 서비스
		if (CollectionUtils.isNotEmpty(model.getServiceList())) {
			for (SwsServiceModel serviceModel : model.getServiceList()) {
				if ("C".equals(serviceModel.getEditFlag())) {
					serviceModel.setMdmSwsWorkId(model.getMdmSwsWorkId());
					swsMapper.insertSwsService(serviceModel);
				} else if ("U".equals(serviceModel.getEditFlag())) {
					swsMapper.updateSwsService(serviceModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteServiceList())) {
			for (SwsServiceModel serviceModel : model.getDeleteServiceList()) {
				swsMapper.deleteSwsService(serviceModel);
			}
		}
		// 공구
		if (CollectionUtils.isNotEmpty(model.getToolList())) {
			for (SwsToolModel toolModel : model.getToolList()) {
				if ("C".equals(toolModel.getEditFlag())) {
					toolModel.setMdmSwsWorkId(model.getMdmSwsWorkId());
					swsMapper.insertSwsTool(toolModel);
				} else if ("U".equals(toolModel.getEditFlag())) {
					swsMapper.updateSwsTool(toolModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteToolList())) {
			for (SwsToolModel toolModel : model.getDeleteToolList()) {
				swsMapper.deleteSwsTool(toolModel);
			}
		}
		// 작업자
		if (CollectionUtils.isNotEmpty(model.getWorkerList())) {
			for (SwsWorkerModel workerModel : model.getWorkerList()) {
				if ("C".equals(workerModel.getEditFlag())) {
					workerModel.setMdmSwsWorkId(model.getMdmSwsWorkId());
					swsMapper.insertSwsWorker(workerModel);
				} else if ("U".equals(workerModel.getEditFlag())) {
					swsMapper.updateSwsWorker(workerModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteWorkerList())) {
			for (SwsWorkerModel workerModel : model.getDeleteWorkerList()) {
				swsMapper.deleteSwsWorker(workerModel);
			}
		}
	}

	@Transactional
	public int deleteSwsWork(String mdmSwsWorkId) throws Exception {
		return swsMapper.deleteSwsWork(mdmSwsWorkId);
	}

	// 안전작업표준 설비
    public List<SwsEquipmentModel> getSwsEquipments(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsEquipments(defaultParam);
    }
	@Transactional
	public int insertSwsEquipment(List<SwsEquipmentModel> model) throws Exception {
		int result = 0;
		for (SwsEquipmentModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				if (dom.getMainEquipFlag().equals("Y")) {
					swsMapper.deleteSwsEquipByMain(dom);
				}
				result += swsMapper.insertSwsEquipment(dom);
			}
		}
		return result;
	}
	@Transactional
	public int deleteSwsEquipment(List<SwsEquipmentModel> model) throws Exception {
		int result = 0;
		for (SwsEquipmentModel dom : model) {
			result += swsMapper.deleteSwsEquipment(dom);
		}
		return result;
	}

	@Transactional
	public int deleteSwsCost(List<SwsCostModel> model) throws Exception {
		int result = 0;
		for (SwsCostModel dom : model) {
			result += swsMapper.deleteSwsCost(dom);
		}
		return result;
	}

	// 안전작업표준 작업자재
    public List<SwsMaterialModel> getSwsMaterials(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsMaterials(defaultParam);
    }
	@Transactional
	public int saveSwsMaterial(List<SwsMaterialModel> model) throws Exception {
		int result = 0;
		for (SwsMaterialModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += swsMapper.insertSwsMaterial(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += swsMapper.updateSwsMaterial(dom);
			}
		}
		return result;
	}
	@Transactional
	public int deleteSwsMaterial(List<SwsMaterialModel> model) throws Exception {
		int result = 0;
		for (SwsMaterialModel dom : model) {
			result += swsMapper.deleteSwsMaterial(dom);
		}
		return result;
	}

	// 안전작업표준 용역서비스
    public List<SwsServiceModel> getSwsServices(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsServices(defaultParam);
    }
	@Transactional
	public int saveSwsService(List<SwsServiceModel> model) throws Exception {
		int result = 0;
		for (SwsServiceModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += swsMapper.insertSwsService(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += swsMapper.updateSwsService(dom);
			}
		}
		return result;
	}
	@Transactional
	public int deleteSwsService(List<SwsServiceModel> model) throws Exception {
		int result = 0;
		for (SwsServiceModel dom : model) {
			result += swsMapper.deleteSwsService(dom);
		}
		return result;
	}

	// 안전작업표준 공구
    public List<SwsToolModel> getSwsTools(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsTools(defaultParam);
    }
	@Transactional
	public int saveSwsTool(List<SwsToolModel> model) throws Exception {
		int result = 0;
		for (SwsToolModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += swsMapper.insertSwsTool(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += swsMapper.updateSwsTool(dom);
			}
		}
		return result;
	}
	@Transactional
	public int deleteSwsTool(List<SwsToolModel> model) throws Exception {
		int result = 0;
		for (SwsToolModel dom : model) {
			result += swsMapper.deleteSwsTool(dom);
		}
		return result;
	}

	// 안전작업표준 작업자
    public List<SwsWorkerModel> getSwsWorkers(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsWorkers(defaultParam);
    }
	@Transactional
	public int saveSwsWorker(List<SwsWorkerModel> model) throws Exception {
		int result = 0;
		for (SwsWorkerModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += swsMapper.insertSwsWorker(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += swsMapper.updateSwsWorker(dom);
			}
		}
		return result;
	}
	@Transactional
	public int deleteSwsWorker(List<SwsWorkerModel> model) throws Exception {
		int result = 0;
		for (SwsWorkerModel dom : model) {
			result += swsMapper.deleteSwsWorker(dom);
		}
		return result;
	}
}
