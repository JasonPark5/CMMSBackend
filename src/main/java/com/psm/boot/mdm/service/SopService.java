package com.psm.boot.mdm.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.CommService;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.mdm.controller.SopCriteria;
import com.psm.boot.mdm.mapper.SopMapper;
import com.psm.boot.mdm.model.SopChemModel;
import com.psm.boot.mdm.model.SopListModel;
import com.psm.boot.mdm.model.SopMmModel;
import com.psm.boot.mdm.model.SopModel;
import com.psm.boot.mdm.model.SopStepHazardFactorModel;
import com.psm.boot.mdm.model.SopStepModel;

@Service
public class SopService {
	@Autowired
	private SopMapper sopMapper;
	@Autowired
	private CommService commService;
	@Autowired
	private UploadService uploadService;

    public List<SopListModel> getSopStepList(SopCriteria defaultParam) throws Exception {
		return sopMapper.getSopStepList(defaultParam);
    }
    public List<SopListModel> getSoplisthazard(SopCriteria defaultParam) throws Exception {
		return sopMapper.getSoplisthazard(defaultParam);
    }
    public List<SopListModel> getSoplisthazardreason(SopCriteria defaultParam) throws Exception {
    	List<SopListModel> returnModel = new ArrayList<SopListModel>();
    	List<SopListModel> rusult = sopMapper.getSoplisthazardreason(defaultParam);
    	
    	for(SopListModel dom: rusult) {
    		if (StringUtil.isNotEmpty(dom.getSysAttachFileId())) {
        		dom.setDownPath(uploadService.getImageToByteParamTask(dom.getSysAttachFileId()));
    		}
    		returnModel.add(dom);
    	}
    	
		return returnModel;
    }
    public List<SopListModel> getSoplistProcesshazards(SopCriteria defaultParam) throws Exception {
    	return sopMapper.getSoplistProcesshazards(defaultParam);
    }
    public List<SopListModel> getSoplistProcesshazardreasons(SopCriteria defaultParam) throws Exception {
    	return sopMapper.getSoplistProcesshazardreasons(defaultParam);
    }
    public List<SopListModel> getProcessSophazard(SopCriteria defaultParam) throws Exception {
    	return sopMapper.getProcessSophazard(defaultParam);
    }

	// 안전작업표준
    public List<SopModel> getSops(SopCriteria defaultParam) throws Exception {
		return sopMapper.getSops(defaultParam);
    }
    public List<SopModel> getSopRevs(SopCriteria defaultParam) throws Exception {
		return sopMapper.getSopRevs(defaultParam);
    }
    public SopModel getSop(SopCriteria defaultParam, String mdmSopId) throws Exception {
    	defaultParam.setMdmSopId(mdmSopId);
		return sopMapper.getSop(defaultParam);
    }
    public int checkSop(SopCriteria defaultParam, String sopNo) throws Exception {
    	defaultParam.setSopNo(sopNo);
        return sopMapper.checkSop(defaultParam);
    }
	@Transactional
	public void insertSop(SopModel model) throws Exception {
		if (model.getSysRevision() == 1) {
			model.setRevisionNum(commService.getRevisoinNum(""));
		}
		sopMapper.insertSop(model);
		// 개정일 경우 작업단계/잠재위험성별 원인결과를 개정데이터로 생성
		if (model.getRevisionFlag().equals("Y")) {
			
			// 관련설비 저장
			SopCriteria defaultParamMm1 = new SopCriteria();
			defaultParamMm1.setMdmSopId(model.getGroupId());
			defaultParamMm1.setEquipMachineTypeCd("EMT0000001");
		    List<SopMmModel> _mm1 = sopMapper.getSopMms(defaultParamMm1);
			for (SopMmModel _domMm1 : _mm1) {
				_domMm1.setMdmSopId(model.getMdmSopId());
				sopMapper.insertSopMm(_domMm1);
			}
			// 관련 유해위험기계기구 저장
			SopCriteria defaultParamMm2 = new SopCriteria();
			defaultParamMm2.setMdmSopId(model.getGroupId());
			defaultParamMm2.setEquipMachineTypeCd("EMT0000002");
		    List<SopMmModel> _mm2 = sopMapper.getSopMms(defaultParamMm2);
			for (SopMmModel _domMm2 : _mm2) {
				_domMm2.setMdmSopId(model.getMdmSopId());
				sopMapper.insertSopMm(_domMm2);
			}
			// 관련 화학자재 저장
			SopCriteria defaultParamChem = new SopCriteria();
			defaultParamChem.setMdmSopId(model.getGroupId());
		    List<SopChemModel> _chem = sopMapper.getSopChems(defaultParamChem);
			for (SopChemModel _domChem : _chem) {
				_domChem.setMdmSopId(model.getMdmSopId());
				sopMapper.insertSopChem(_domChem);
			}

			SopCriteria defaultParam = new SopCriteria();
			defaultParam.setMdmSopId(model.getGroupId());
			List<SopStepModel> _step = sopMapper.getSopSteps(defaultParam);
			for (SopStepModel _dom1 : _step) {
				// 작업단계 저장
				String _stepId = _dom1.getJobStepId();
				_dom1.setMdmSopId(model.getMdmSopId());
				_dom1.setRegUserId(model.getRegUserId());
				sopMapper.insertSopStep(_dom1);
				SopCriteria defaultParam2 = new SopCriteria();
				defaultParam2.setMdmSopId(model.getGroupId());
				defaultParam2.setJobStepId(_stepId);
				// 잠재위험성별 원인결과 저장
				List<SopStepHazardFactorModel> _hazard = sopMapper.getSopStepHazardFactors(defaultParam2);
				for (SopStepHazardFactorModel _dom2 : _hazard) {
					_dom2.setMdmSopId(model.getMdmSopId());
					_dom2.setRegUserId(model.getRegUserId());
					_dom2.setJobStepId(_dom1.getJobStepId());
					sopMapper.insertSopStepHazardFactor(_dom2);
				}
			}
		}
	}	
	@Transactional
	public void updateSop(SopModel model) throws Exception {
		sopMapper.updateSop(model);
	}	
	@Transactional
	public int deleteSop(String mdmSopId) throws Exception {
		SopModel model = new SopModel();
		model.setMdmSopId(mdmSopId);
		return sopMapper.deleteSop(model);
	}

	// 안전작업표준 작업단계
    public List<SopStepModel> getSopSteps(SopCriteria defaultParam, String mdmSopId) throws Exception {
    	defaultParam.setMdmSopId(mdmSopId);
		return sopMapper.getSopSteps(defaultParam);
    }
    public SopStepModel getSopStep(SopCriteria defaultParam, String mdmSopId, String jobStepNo) throws Exception {
    	defaultParam.setMdmSopId(mdmSopId);
    	defaultParam.setJobStepNo(jobStepNo);
		return sopMapper.getSopStep(defaultParam);
    }
	@Transactional
	public int saveSopStep(List<SopStepModel> model) throws Exception {
		int result = 0;
		for (SopStepModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				String tempKey = dom.getJobStepId();
				result += sopMapper.insertSopStep(dom);
				String key = dom.getJobStepId();
				uploadService.updateTaskKeyForTable(new UploadModel("SOP_STEP_PHOTO", key, tempKey));
			} else if (dom.getEditFlag().equals("U")) {
				result += sopMapper.updateSopStep(dom);
			}
		}
		return result;
	}	
	@Transactional
	public void insertSopStep(SopStepModel model) throws Exception {
		sopMapper.insertSopStep(model);
	}	
	@Transactional
	public void updateSopStep(SopStepModel model) throws Exception {
		sopMapper.updateSopStep(model);
	}	
	@Transactional
	public int deleteSopStep(List<SopStepModel> model) throws Exception {
		int result = 0;
		for (SopStepModel dom : model) {
			result += sopMapper.deleteSopStep(dom);
		}
		return result;
	}

	// 안전작업표준 설비/유해위험기구
    public List<SopMmModel> getSopMms(SopCriteria defaultParam) throws Exception {
		return sopMapper.getSopMms(defaultParam);
    }
	@Transactional
	public int insertSopMm(List<SopMmModel> model) throws Exception {
		int result = 0;
		for (SopMmModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += sopMapper.insertSopMm(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteSopMm(List<SopMmModel> model) throws Exception {
		int result = 0;
		for (SopMmModel dom : model) {
			result += sopMapper.deleteSopMm(dom);
		}
		return result;
	}

	// 안전작업표준 화학물질
    public List<SopChemModel> getSopChems(SopCriteria defaultParam) throws Exception {
		return sopMapper.getSopChems(defaultParam);
    }
	@Transactional
	public int insertSopChem(List<SopChemModel> model) throws Exception {
		int result = 0;
		for (SopChemModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += sopMapper.insertSopChem(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteSopChem(List<SopChemModel> model) throws Exception {
		int result = 0;
		for (SopChemModel dom : model) {
			result += sopMapper.deleteSopChem(dom);
		}
		return result;
	}

	// 안전작업표준 작업단계별 잠재위험성
    public List<SopStepHazardFactorModel> getSopStepHazardFactors(SopCriteria defaultParam, String mdmSopId, String jobStepNo) throws Exception {
    	defaultParam.setMdmSopId(mdmSopId);
    	defaultParam.setJobStepNo(jobStepNo);
		return sopMapper.getSopStepHazardFactors(defaultParam);
    }
	@Transactional
	public int saveSopStepHazardFactor(List<SopStepHazardFactorModel> model) throws Exception {
		int result = 0;
		for (SopStepHazardFactorModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += sopMapper.insertSopStepHazardFactor(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += sopMapper.updateSopStepHazardFactor(dom);
			}
		}
		return result;
	}	
	@Transactional
	public void insertSopStepHazardFactor(SopStepHazardFactorModel model) throws Exception {
		sopMapper.insertSopStepHazardFactor(model);
	}	
	@Transactional
	public void updateSopStepHazardFactor(SopStepHazardFactorModel model) throws Exception {
		sopMapper.updateSopStepHazardFactor(model);
	}	
	@Transactional
	public int deleteSopStepHazardFactor(List<SopStepHazardFactorModel> model) throws Exception {
		int result = 0;
		for (SopStepHazardFactorModel dom : model) {
			result += sopMapper.deleteSopStepHazardFactor(dom);
		}
		return result;
	}
}
