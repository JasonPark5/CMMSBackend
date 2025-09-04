package com.psm.boot.mdm.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.CommService;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.mdm.controller.EquipmentBomCriteria;
import com.psm.boot.mdm.controller.EquipmentClassItemCriteria;
import com.psm.boot.mdm.controller.SwsCriteria;
import com.psm.boot.mdm.mapper.EquipmentClassItemMapper;
import com.psm.boot.mdm.model.*;
import com.psm.boot.min.model.EquipmentDailyItemModel;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.mapper.WorkOrderResultMapper;
import com.psm.boot.wod.model.WorkOrderResultBreakdownCodeModel;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.mdm.controller.EquipmentCriteria;
import com.psm.boot.mdm.mapper.EquipmentBomMapper;
import com.psm.boot.mdm.mapper.EquipmentMapper;
import com.psm.boot.mdm.mapper.ProcessMapper;

@Service
public class EquipmentService {
	@Autowired
	private EquipmentMapper equipmentMapper;
	@Autowired
	private ProcessMapper processMapper;
	@Autowired
	private EquipmentBomMapper equipmentBomMapper;
	@Autowired
	private EquipmentClassItemMapper equipmentClassItemMapper;
	@Value("${frontendmobile.url}")
	private String frontEndMobileUrl;
	@Autowired
	private UploadService uploadService;
	@Autowired
	private CommService commService;
	@Autowired
	private WorkOrderResultMapper workOrderResultMapper;

    public List<EquipmentModel> getEquipments(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipments(defaultParam);
    }

    public List<EquipmentModel> getEquipmentRevs(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentRevs(defaultParam);
    }

    public EquipmentModel getEquipment(EquipmentCriteria defaultParam) throws Exception {
    	EquipmentModel _model = equipmentMapper.getEquipment(defaultParam);
		_model.setOperationList(equipmentMapper.getEquipmentOperations(defaultParam));
		_model.setBreakList(equipmentMapper.getEquipmentBreakdowns(defaultParam));
		if (_model != null && _model.getSubProcessCd() != null) {
			Map<String, Object> criteria = new HashMap<String, Object>();
			criteria.put("defaultParam", _model.getSubProcessCd().split(","));
			_model.setProcessCds(processMapper.getProcessByCodeNames(criteria));
		}
		return _model;
    }
	public List<EquipmentModel> getEquipmentOperationRevs(EquipmentCriteria defaultParam) throws Exception {
		List<EquipmentModel> equipList = equipmentMapper.getEquipmentOperationRevs(defaultParam);
		if (CollectionUtils.isNotEmpty(equipList)) {
			for (EquipmentModel _model : equipList) {
				defaultParam.setEquipmentCd(_model.getEquipmentCd());
				_model.setOperationList(equipmentMapper.getEquipmentOperations(defaultParam));
				_model.setBreakList(equipmentMapper.getEquipmentBreakdowns(defaultParam));
			}
		}
		return equipList;
	}
    public EquipmentModel getEquipmentOperation(EquipmentCriteria defaultParam) throws Exception {
    	EquipmentModel _model = equipmentMapper.getEquipmentOperation(defaultParam);
		_model.setOperationList(equipmentMapper.getEquipmentOperations(defaultParam));
		_model.setBreakList(equipmentMapper.getEquipmentBreakdowns(defaultParam));
		if (CollectionUtils.isNotEmpty(_model.getBreakList())) {
			for (EquipmentBreakdownModel model: _model.getBreakList()) {
				if (model.getIsUpdate().equals("Y")) {
					defaultParam.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
					model.setActionList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(), "", "ACTION", "Y"));
					model.setCauseList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(),"", "CAUSE", "Y"));
					model.setPhenomenonList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(), "","PHENOMENON", "Y"));
					model.setActions(new String[] {});
					model.setCauses(new String[] {});
					model.setPhenomenons(new String[] {});
				} else if (model.getIsUpdate().equals("N")) {
					model.setActionList(equipmentMapper.getEquipmentBreakdownCodes("", model.getWorkResultBreakdownId(), "ACTION", "N"));
					model.setCauseList(equipmentMapper.getEquipmentBreakdownCodes("", model.getWorkResultBreakdownId(), "CAUSE", "N"));
					model.setPhenomenonList(equipmentMapper.getEquipmentBreakdownCodes("", model.getWorkResultBreakdownId(), "PHENOMENON", "N"));
					model.setActions(new String[] {});
					model.setCauses(new String[] {});
					model.setPhenomenons(new String[] {});

				}
			}
		}
		return _model;
    }
    public int checkEquipment(EquipmentCriteria defaultParam, String equipmentNo) throws Exception {
    	defaultParam.setEquipmentNo(equipmentNo);
        return equipmentMapper.checkEquipment(defaultParam);
    }
	@Transactional
	public void insertEquipment(EquipmentModel model) throws Exception {
		if (model.getSysRevision() == 1) {
			model.setRevisionNum(commService.getRevisoinNum(""));
		}
		String _preEquipmentCd = model.getEquipmentCd();
		equipmentMapper.insertEquipment(model);

		if (model.getRevisionFlag().equals("Y")) {
			EquipmentCriteria defaultParam = new EquipmentCriteria();
			EquipmentClassItemCriteria itemDefaultParam = new EquipmentClassItemCriteria();
			EquipmentBomCriteria bomDefaultParam = new EquipmentBomCriteria();

			defaultParam.setEquipmentCd(_preEquipmentCd);
			itemDefaultParam.setEquipmentCd(_preEquipmentCd);
			bomDefaultParam.setEquipmentCd(_preEquipmentCd);


			// 점검항목 (일상점검)
			itemDefaultParam.setCheckItemPartCd("CIPC000001");
			List<EquipmentDailyItemModel> _model1 = equipmentClassItemMapper.getEquipmentDailyItems(itemDefaultParam);
			if (CollectionUtils.isNotEmpty(_model1)) {
				for (EquipmentDailyItemModel _dom1 : _model1) {
					_dom1.setEquipmentCd(model.getEquipmentCd());
					_dom1.setRegUserId(model.getRegUserId());
					equipmentClassItemMapper.insertEquipmentDailyItem(_dom1);
				}
			}
			// 점검항목 (예방점검)
			itemDefaultParam.setCheckItemPartCd("CIPC000002");
			List<EquipmentDailyItemModel> _model2 = equipmentClassItemMapper.getEquipmentDailyItems(itemDefaultParam);
			if (CollectionUtils.isNotEmpty(_model2)) {
				for (EquipmentDailyItemModel _dom1 : _model2) {
					_dom1.setEquipmentCd(model.getEquipmentCd());
					_dom1.setRegUserId(model.getRegUserId());
					equipmentClassItemMapper.insertEquipmentDailyItem(_dom1);
				}
			}

			// 설비사양
			List<EquipmentSpecModel> _model3 = equipmentMapper.getEquipmentSpecs(defaultParam);
			if (CollectionUtils.isNotEmpty(_model3)) {
				for (EquipmentSpecModel _dom3 : _model3) {
					_dom3.setEquipmentCd(model.getEquipmentCd());
					_dom3.setRegUserId(model.getRegUserId());
					equipmentMapper.insertEquipmentSpec(_dom3);
				}
			}
			// bom
			List<EquipmentBomModel> _model4 = equipmentBomMapper.getEquipmentBoms(bomDefaultParam);
			if (CollectionUtils.isNotEmpty(_model4)) {
				for (EquipmentBomModel _dom4 : _model4) {
					_dom4.setEquipmentCd(model.getEquipmentCd());
					_dom4.setRegUserId(model.getRegUserId());
					equipmentBomMapper.insertEquipmentBom(_dom4);
				}
			}
			// 고장정보
			List<EquipmentBreakdownModel> _model5 = equipmentMapper.getEquipmentBreakdowns(defaultParam);
			if (CollectionUtils.isNotEmpty(_model5)) {
				for (EquipmentBreakdownModel _dom5 : _model5) {
					_dom5.setEquipmentCd(model.getEquipmentCd());
					_dom5.setRegUserId(model.getRegUserId());
					equipmentMapper.insertEquipmentBreakdown(_dom5);

					defaultParam.setEquipmentBreakdownId(_dom5.getEquipmentBreakdownId());
					_dom5.setActionList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(), "", "ACTION", "Y"));

					_dom5.setCauseList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(),"", "CAUSE", "Y"));
					_dom5.setPhenomenonList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(),"", "PHENOMENON", "Y"));

					equipmentMapper.deleteEquipmentBreakdownCode(_dom5);
					for(EquipmentBreakdownCodeModel dom: _dom5.getActionList()) {
						dom.setEquipmentBreakdownId(_dom5.getEquipmentBreakdownId());
						equipmentMapper.insertEquipmentBreakdownCode(dom);
					}
					for(EquipmentBreakdownCodeModel dom: _dom5.getCauseList()) {
						dom.setEquipmentBreakdownId(_dom5.getEquipmentBreakdownId());
						equipmentMapper.insertEquipmentBreakdownCode(dom);
					}
					for(EquipmentBreakdownCodeModel dom: _dom5.getPhenomenonList()) {
						dom.setEquipmentBreakdownId(_dom5.getEquipmentBreakdownId());
						equipmentMapper.insertEquipmentBreakdownCode(dom);
					}
				}
			}
			// 고장시간
			List<EquipmentOperationModel> _model6 = equipmentMapper.getEquipmentOperations(defaultParam);
			if (CollectionUtils.isNotEmpty(_model6)) {
				for (EquipmentOperationModel _dom6 : _model6) {
					_dom6.setEquipmentCd(model.getEquipmentCd());
					_dom6.setRegUserId(model.getRegUserId());
					equipmentMapper.insertEquipmentOperation(_dom6);
				}
			}

		} else {
			// 설비 일상점검 항목 초기 저장
			EquipmentModel _itemmodel = new EquipmentModel();
			_itemmodel.setEquipmentCd(model.getEquipmentCd());
			_itemmodel.setEquipmentTypeCd(model.getEquipmentTypeCd());
			_itemmodel.setRegUserId(model.getRegUserId());
			equipmentMapper.insertEquipmentDailyItem(_itemmodel);
			// 설비 일상점검 항목 초기 저장
			EquipmentModel _itemmodel2 = new EquipmentModel();
			_itemmodel2.setEquipmentCd(model.getEquipmentCd());
			_itemmodel2.setEquipmentTypeCd(model.getEquipmentTypeCd());
			_itemmodel2.setRegUserId(model.getRegUserId());
			equipmentMapper.insertEquipmentDeteriorItem(_itemmodel2);
			// 설비 BOM 상위설비 저장
			EquipmentBomModel _bommodel = new EquipmentBomModel();
			_bommodel.setPlantCd(model.getPlantCd());
			_bommodel.setEquipmentCd(model.getEquipmentCd());
			_bommodel.setEquipmentBomTypeCd("EBTC000001"); // 설비
			_bommodel.setEquipmentBomName(model.getEquipmentName());
			_bommodel.setEquipmentBomConnCd(model.getEquipmentCd());
			_bommodel.setUseFlag("Y");
			_bommodel.setSortOrder(1);
			_bommodel.setRegUserId(model.getRegUserId());
			equipmentBomMapper.insertEquipmentBom(_bommodel);
		}

		if (CollectionUtils.isNotEmpty(model.getRevEquipList())) {
			for (EquipmentOperTimeModel timeModel : model.getRevEquipList()) {
				equipmentMapper.updateEquipmentRevOperTime(timeModel);
			}
		}
	}	
	public void updateEquipment(EquipmentModel model) throws Exception {
		equipmentMapper.updateEquipment(model);
		if (CollectionUtils.isNotEmpty(model.getRevEquipList())) {
			for (EquipmentOperTimeModel timeModel : model.getRevEquipList()) {
				equipmentMapper.updateEquipmentRevOperTime(timeModel);
			}
		}
	}
	public void updateEquipmentOperation(EquipmentModel model) throws Exception {
		equipmentMapper.updateEquipmentMstOperation(model);

		if(CollectionUtils.isNotEmpty(model.getOperationList())) {
			for (EquipmentOperationModel operationModel : model.getOperationList()) {
				if ("C".equals(operationModel.getEditFlag())) {
					equipmentMapper.insertEquipmentOperation(operationModel);
				} else if ("U".equals(operationModel.getEditFlag())) {
					equipmentMapper.updateEquipmentOperation(operationModel);
				}
			}
		}
		if(CollectionUtils.isNotEmpty(model.getDeleteOperationList())) {
			for (EquipmentOperationModel operationModel : model.getDeleteOperationList()) {
				equipmentMapper.deleteEquipmentOperation(operationModel);
			}
		}

		if(CollectionUtils.isNotEmpty(model.getBreakList())) {
			for (EquipmentBreakdownModel breakdownModel : model.getBreakList()) {
				if ("C".equals(model.getEditFlag())) {
					String tempKey = breakdownModel.getEquipmentBreakdownId();
					equipmentMapper.insertEquipmentBreakdown(breakdownModel);
					String key = breakdownModel.getEquipmentBreakdownId();
					uploadService.updateTaskKeyForTable(new UploadModel("EQUIPMENT_RESULT_FILE", key, tempKey));
				} else {
					equipmentMapper.updateEquipmentBreakdown(breakdownModel);
				}
				equipmentMapper.deleteEquipmentBreakdownCode(breakdownModel);
				for(EquipmentBreakdownCodeModel dom: breakdownModel.getActionList()) {
					dom.setEquipmentBreakdownId(breakdownModel.getEquipmentBreakdownId());
					equipmentMapper.insertEquipmentBreakdownCode(dom);
				}
				for(EquipmentBreakdownCodeModel dom: breakdownModel.getCauseList()) {
					dom.setEquipmentBreakdownId(breakdownModel.getEquipmentBreakdownId());
					equipmentMapper.insertEquipmentBreakdownCode(dom);
				}
				for(EquipmentBreakdownCodeModel dom: breakdownModel.getPhenomenonList()) {
					dom.setEquipmentBreakdownId(breakdownModel.getEquipmentBreakdownId());
					equipmentMapper.insertEquipmentBreakdownCode(dom);
				}
			}
		}
		if(CollectionUtils.isNotEmpty(model.getDeleteBreakList())) {
			for (EquipmentBreakdownModel breakdownModel : model.getDeleteBreakList()) {
				equipmentMapper.deleteEquipmentBreakdown(breakdownModel);
				equipmentMapper.deleteEquipmentBreakdownCode(breakdownModel);
			}
		}
	}

    public List<EquipmentSpecModel> getEquipmentSpecs(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentSpecs(defaultParam);
    }
	@Transactional
	public int saveEquipmentSpec(List<EquipmentSpecModel> model) throws Exception {
		int result = 0;
		for (EquipmentSpecModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += equipmentMapper.insertEquipmentSpec(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += equipmentMapper.updateEquipmentSpec(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteEquipmentSpec(List<EquipmentSpecModel> model) throws Exception {
		int result = 0;
		for (EquipmentSpecModel dom : model) {
			result += equipmentMapper.deleteEquipmentSpec(dom);
		}
		return result;
	}

    public List<EquipmentRankModel> getEquipmentRanks(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentRanks(defaultParam);
    }
    public EquipmentRankModel getEquipmentRank(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentRank(defaultParam);
    }
	@Transactional
	public int saveEquipmentRank(EquipmentRankModel model) throws Exception {
		int result = 0;
		if (model.getEditFlag().equals("C")) {
			model.setRecordNo(1);
			result += equipmentMapper.insertEquipmentRank(model);
		} else if (model.getEditFlag().equals("R")) {
			result += equipmentMapper.insertEquipmentRank(model);
		} else if (model.getEditFlag().equals("U")) {
			result += equipmentMapper.updateEquipmentRank(model);
		}
		return result;
	}	

    public List<EquipmentMaterialModel> getEquipmentMaterials(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentMaterials(defaultParam);
    }
	@Transactional
	public int saveEquipmentMaterial(List<EquipmentMaterialModel> model) throws Exception {
		int result = 0;
		for (EquipmentMaterialModel dom : model) {
			result += equipmentMapper.insertEquipmentMaterial(dom);
		}
		return result;
	}	
	@Transactional
	public int deleteEquipmentMaterial(List<EquipmentMaterialModel> model) throws Exception {
		int result = 0;
		for (EquipmentMaterialModel dom : model) {
			result += equipmentMapper.deleteEquipmentMaterial(dom);
		}
		return result;
	}

    public List<EquipmentPsmModel> getEquipmentPsm(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentPsm(defaultParam);
    }

    public List<EquipmentLicenseModel> getEquipmentLicense(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentLicense(defaultParam);
    }
	public String getQrUrl() {
		return frontEndMobileUrl;
	}
	@Transactional
	public void resetEquipmentDailyItemByEquipmentCd(EquipmentModel model) throws Exception {
		equipmentMapper.deleteEquipmentDailyItemByEquipmentCd(model.getEquipmentCd());
		
		// 설비 일상점검 항목 초기 저장
		EquipmentModel _itemmodel = new EquipmentModel();
		_itemmodel.setEquipmentCd(model.getEquipmentCd());
		_itemmodel.setEquipmentTypeCd(model.getEquipmentTypeCd());
		_itemmodel.setRegUserId(model.getRegUserId());
		equipmentMapper.insertEquipmentDailyItem(_itemmodel);
	}
	@Transactional
	public void resetEquipmentDeteriorItemByEquipmentCd(EquipmentModel model) throws Exception {
		equipmentMapper.deleteEquipmentDeteriorItemByEquipmentCd(model.getEquipmentCd());

		// 설비 예방점검 항목 초기 저장
		EquipmentModel _itemmodel = new EquipmentModel();
		_itemmodel.setEquipmentCd(model.getEquipmentCd());
		_itemmodel.setEquipmentTypeCd(model.getEquipmentTypeCd());
		_itemmodel.setRegUserId(model.getRegUserId());
		equipmentMapper.insertEquipmentDeteriorItem(_itemmodel);
	}
	public EquipmentBreakdownModel getPrevBreakdownDate(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getPrevBreakdownDate(defaultParam);
	}

	// 작업결과 고장정보
	public List<EquipmentBreakdownModel> getEquipmentBreakdowns(EquipmentCriteria defaultParam) throws Exception {
		List<EquipmentBreakdownModel> models = equipmentMapper.getEquipmentBreakdowns(defaultParam);

		if (CollectionUtils.isNotEmpty(models)) {
			for (EquipmentBreakdownModel model: models) {
				if (model.getIsUpdate().equals("Y")) {
					defaultParam.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
					model.setActionList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(), "", "ACTION", "Y"));
					model.setCauseList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(),"", "CAUSE", "Y"));
					model.setPhenomenonList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(), "","PHENOMENON", "Y"));
					model.setActions(new String[] {});
					model.setCauses(new String[] {});
					model.setPhenomenons(new String[] {});
				} else if (model.getIsUpdate().equals("N")) {
					defaultParam.setWorkResultBreakdownId(model.getWorkResultBreakdownId());
					model.setActionList(equipmentMapper.getEquipmentBreakdownCodes("", model.getWorkResultBreakdownId(), "ACTION", "N"));
					model.setCauseList(equipmentMapper.getEquipmentBreakdownCodes("", model.getWorkResultBreakdownId(), "CAUSE", "N"));
					model.setPhenomenonList(equipmentMapper.getEquipmentBreakdownCodes("", model.getWorkResultBreakdownId(), "PHENOMENON", "N"));
					model.setActions(new String[] {});
					model.setCauses(new String[] {});
					model.setPhenomenons(new String[] {});

				}
			}
		}
		return models;
	 }

	@Transactional
	public int saveEquipmentBreakdown(List<EquipmentBreakdownModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (EquipmentBreakdownModel model : models) {
				if ("Y".equals(model.getIsUpdate())) {
					if ("C".equals(model.getEditFlag())) {
						String tempKey = model.getEquipmentBreakdownId();
						equipmentMapper.insertEquipmentBreakdown(model);
						String key = model.getEquipmentBreakdownId();
						uploadService.updateTaskKeyForTable(new UploadModel("EQUIPMENT_RESULT_FILE", key, tempKey));
					} else if ("U".equals(model.getEditFlag())) {
						equipmentMapper.updateEquipmentBreakdown(model);
					} else {
						equipmentMapper.updateEquipmentBreakdownMttf(model);
					}
					equipmentMapper.deleteEquipmentBreakdownCode(model);
					for (EquipmentBreakdownCodeModel dom : model.getActionList()) {
						dom.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
						equipmentMapper.insertEquipmentBreakdownCode(dom);
					}
					for (EquipmentBreakdownCodeModel dom : model.getCauseList()) {
						dom.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
						equipmentMapper.insertEquipmentBreakdownCode(dom);
					}
					for (EquipmentBreakdownCodeModel dom : model.getPhenomenonList()) {
						dom.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
						equipmentMapper.insertEquipmentBreakdownCode(dom);
					}
				} else if ("N".equals(model.getIsUpdate())) {
					equipmentMapper.updateEquipmentBreakdownMttf(model);
				}
			}
		}
		return 1;
	}

	@Transactional
	public int deleteEquipmentBreakdown(List<EquipmentBreakdownModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (EquipmentBreakdownModel model : models) {
				equipmentMapper.deleteEquipmentBreakdown(model);
				equipmentMapper.deleteEquipmentBreakdownCode(model);
			}
		}
		return 1;
	}
	// 작업결과 고장정보
	public List<EquipmentOperationModel> getEquipmentOperates(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentOperations(defaultParam);
	 }

	@Transactional
	public int saveEquipmentOperate(List<EquipmentOperationModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (EquipmentOperationModel model : models) {
				if ("C".equals(model.getEditFlag())) {
					equipmentMapper.insertEquipmentOperation(model);
				} else if ("U".equals(model.getEditFlag())){
					equipmentMapper.updateEquipmentOperation(model);
				}
			}
		}
		return 1;
	}

	@Transactional
	public int deleteEquipmentOperate(List<EquipmentOperationModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (EquipmentOperationModel model : models) {
				equipmentMapper.deleteEquipmentOperation(model);
			}
		}
		return 1;
	}
	public EquipmentModel getEquipmentManageLog(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentManageLog(defaultParam);
	}
	public List<EquipmentManageLogModel> getEquipmentManageLogs(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipmentManageLogs(defaultParam);
	}
}
