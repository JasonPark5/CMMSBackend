package com.psm.boot.mdm.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.mdm.model.*;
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
	@Value("${frontendmobile.url}")
	private String frontEndMobileUrl;
	@Autowired
	private UploadService uploadService;

    public List<EquipmentModel> getEquipments(EquipmentCriteria defaultParam) throws Exception {
		return equipmentMapper.getEquipments(defaultParam);
    }
    public EquipmentModel getEquipment(EquipmentCriteria defaultParam) throws Exception {
    	EquipmentModel _model = equipmentMapper.getEquipment(defaultParam);
		if (_model != null) {
			Map<String, Object> criteria = new HashMap<String, Object>();
			criteria.put("defaultParam", _model.getSubProcessCd().split(","));
			_model.setProcessCds(processMapper.getProcessByCodeNames(criteria));
		}
		return _model;
    }
    public int checkEquipment(EquipmentCriteria defaultParam, String equipmentNo) throws Exception {
    	defaultParam.setEquipmentNo(equipmentNo);
        return equipmentMapper.checkEquipment(defaultParam);
    }
	@Transactional
	public void insertEquipment(EquipmentModel model) throws Exception {
		equipmentMapper.insertEquipment(model);
		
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
	public void updateEquipment(EquipmentModel model) throws Exception {
		equipmentMapper.updateEquipment(model);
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
				defaultParam.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
				model.setActionList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(), "ACTION"));
				model.setCauseList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(), "CAUSE"));
				model.setPhenomenonList(equipmentMapper.getEquipmentBreakdownCodes(defaultParam.getEquipmentBreakdownId(), "PHENOMENON"));
				model.setActions(new String[] {});
				model.setCauses(new String[] {});
				model.setPhenomenons(new String[] {});
			}
		}
		return models;
	 }

	@Transactional
	public int saveEquipmentBreakdown(List<EquipmentBreakdownModel> models) throws Exception {
		if (CollectionUtils.isNotEmpty(models)) {
			for (EquipmentBreakdownModel model : models) {
				if ("C".equals(model.getEditFlag())) {
					String tempKey = model.getEquipmentBreakdownId();
					equipmentMapper.insertEquipmentBreakdown(model);
					String key = model.getEquipmentBreakdownId();
					uploadService.updateTaskKeyForTable(new UploadModel("EQUIPMENT_RESULT_FILE", key, tempKey));
				} else {
					equipmentMapper.updateEquipmentBreakdown(model);
				}
				equipmentMapper.deleteEquipmentBreakdownCode(model);
				for(EquipmentBreakdownCodeModel dom: model.getActionList()) {
					dom.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
					equipmentMapper.insertEquipmentBreakdownCode(dom);
				}
				for(EquipmentBreakdownCodeModel dom: model.getCauseList()) {
					dom.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
					equipmentMapper.insertEquipmentBreakdownCode(dom);
				}
				for(EquipmentBreakdownCodeModel dom: model.getPhenomenonList()) {
					dom.setEquipmentBreakdownId(model.getEquipmentBreakdownId());
					equipmentMapper.insertEquipmentBreakdownCode(dom);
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
}
