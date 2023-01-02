package com.psm.boot.mdm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.CommService;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.mdm.controller.SwsCriteria;
import com.psm.boot.mdm.mapper.SwsMapper;
import com.psm.boot.mdm.model.SwsEquipmentModel;
import com.psm.boot.mdm.model.SwsLocationModel;
import com.psm.boot.mdm.model.SwsMaterialModel;
import com.psm.boot.mdm.model.SwsModel;
import com.psm.boot.mdm.model.SwsServiceModel;
import com.psm.boot.mdm.model.SwsStepModel;
import com.psm.boot.mdm.model.SwsToolModel;
import com.psm.boot.mdm.model.SwsWorkerModel;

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
		return swsMapper.getSws(defaultParam);
    }
	public void insertSws(SwsModel model) throws Exception {
		if (model.getSysRevision() == 1) {
			model.setRevisionNum(commService.getRevisoinNum(""));
		}
		String _preMdmSwsId = model.getMdmSwsId();
		swsMapper.insertSws(model);
		// 개정일 경우 작업단계등을 개정데이터로 생성
		if (model.getRevisionFlag().equals("Y")) {
			
			// 관련설비 저장
			SwsCriteria defaultParam1 = new SwsCriteria();
			defaultParam1.setMdmSwsId(_preMdmSwsId);
		    List<SwsEquipmentModel> _model1 = swsMapper.getSwsEquipments(defaultParam1);
			for (SwsEquipmentModel _dom1 : _model1) {
				_dom1.setMdmSwsId(model.getMdmSwsId());
				_dom1.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsEquipment(_dom1);
			}
			
			// 관련장소 저장
			SwsCriteria defaultParam2 = new SwsCriteria();
			defaultParam2.setMdmSwsId(_preMdmSwsId);
		    List<SwsLocationModel> _model2 = swsMapper.getSwsLocations(defaultParam2);
			for (SwsLocationModel _dom2 : _model2) {
				_dom2.setMdmSwsId(model.getMdmSwsId());
				_dom2.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsLocation(_dom2);
			}
			
			// 관련자재 저장
			SwsCriteria defaultParam3 = new SwsCriteria();
			defaultParam3.setMdmSwsId(_preMdmSwsId);
		    List<SwsMaterialModel> _model3 = swsMapper.getSwsMaterials(defaultParam3);
			for (SwsMaterialModel _dom3 : _model3) {
				_dom3.setMdmSwsId(model.getMdmSwsId());
				_dom3.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsMaterial(_dom3);
			}
			
			// 관련용역서비스 저장
			SwsCriteria defaultParam4 = new SwsCriteria();
			defaultParam4.setMdmSwsId(_preMdmSwsId);
		    List<SwsServiceModel> _model4 = swsMapper.getSwsServices(defaultParam4);
			for (SwsServiceModel _dom4 : _model4) {
				_dom4.setMdmSwsId(model.getMdmSwsId());
				_dom4.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsService(_dom4);
			}
			
			// 관련공구 저장
			SwsCriteria defaultParam5 = new SwsCriteria();
			defaultParam5.setMdmSwsId(_preMdmSwsId);
		    List<SwsToolModel> _model5 = swsMapper.getSwsTools(defaultParam5);
			for (SwsToolModel _dom5 : _model5) {
				_dom5.setMdmSwsId(model.getMdmSwsId());
				_dom5.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsTool(_dom5);
			}
			
			// 관련작업자 저장
			SwsCriteria defaultParam6 = new SwsCriteria();
			defaultParam6.setMdmSwsId(_preMdmSwsId);
		    List<SwsWorkerModel> _model6 = swsMapper.getSwsWorkers(defaultParam6);
			for (SwsWorkerModel _dom6 : _model6) {
				_dom6.setMdmSwsId(model.getMdmSwsId());
				_dom6.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsWorker(_dom6);
			}

			// 작업단계 저장
			SwsCriteria defaultParam = new SwsCriteria();
			defaultParam.setMdmSwsId(_preMdmSwsId);
			List<SwsStepModel> _step = swsMapper.getSwsSteps(defaultParam);
			for (SwsStepModel _dom : _step) {
				_dom.setMdmSwsId(model.getMdmSwsId());
				_dom.setRegUserId(model.getRegUserId());
				swsMapper.insertSwsStep(_dom);
			}
		}
	}	
	public void updateSws(SwsModel model) throws Exception {
		swsMapper.updateSws(model);
	}	
	public int deleteSws(String mdmSwsId) throws Exception {
		SwsModel model = new SwsModel();
		model.setMdmSwsId(mdmSwsId);
		return swsMapper.deleteSws(model);
	}

	// 안전작업표준 작업단계
    public List<SwsStepModel> getSwsSteps(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsSteps(defaultParam);
    }
	public int saveSwpStep(List<SwsStepModel> model) throws Exception {
		int result = 0;
		for (SwsStepModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				String tempKey = dom.getMdmSwsStepId();
				result += swsMapper.insertSwsStep(dom);
				String key = dom.getMdmSwsStepId();
				uploadService.updateTaskKeyForTable(new UploadModel("SWS_STEP_FILE", key, tempKey));
			} else if (dom.getEditFlag().equals("U")) {
				result += swsMapper.updateSwsStep(dom);
			}
		}
		return result;
	}	
	public int deleteSwsStep(List<SwsStepModel> model) throws Exception {
		int result = 0;
		for (SwsStepModel dom : model) {
			result += swsMapper.deleteSwsStep(dom);
		}
		return result;
	}

	// 안전작업표준 설비
    public List<SwsEquipmentModel> getSwsEquipments(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsEquipments(defaultParam);
    }
	public int insertSwsEquipment(List<SwsEquipmentModel> model) throws Exception {
		int result = 0;
		for (SwsEquipmentModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += swsMapper.insertSwsEquipment(dom);
			}
		}
		return result;
	}	
	public int deleteSwsEquipment(List<SwsEquipmentModel> model) throws Exception {
		int result = 0;
		for (SwsEquipmentModel dom : model) {
			result += swsMapper.deleteSwsEquipment(dom);
		}
		return result;
	}

	// 안전작업표준 장소
    public List<SwsLocationModel> getSwsLocations(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsLocations(defaultParam);
    }
	public int insertSwsLocation(List<SwsLocationModel> model) throws Exception {
		int result = 0;
		for (SwsLocationModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += swsMapper.insertSwsLocation(dom);
			}
		}
		return result;
	}	
	public int deleteSwsLocation(List<SwsLocationModel> model) throws Exception {
		int result = 0;
		for (SwsLocationModel dom : model) {
			result += swsMapper.deleteSwsLocation(dom);
		}
		return result;
	}

	// 안전작업표준 작업자재
    public List<SwsMaterialModel> getSwsMaterials(SwsCriteria defaultParam) throws Exception {
		return swsMapper.getSwsMaterials(defaultParam);
    }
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
	public int deleteSwsWorker(List<SwsWorkerModel> model) throws Exception {
		int result = 0;
		for (SwsWorkerModel dom : model) {
			result += swsMapper.deleteSwsWorker(dom);
		}
		return result;
	}
}
