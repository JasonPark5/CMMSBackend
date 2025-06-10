package com.psm.boot.sys.service;

import com.psm.boot.sys.controller.StepperCriteria;
import com.psm.boot.sys.mapper.StepperMapper;
import com.psm.boot.sys.model.StepperGrpModel;
import com.psm.boot.sys.model.StepperMstModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StepperService {
	@Autowired
	private StepperMapper stepperMapper;

    public List<StepperGrpModel> getStepperGrps(StepperCriteria defaultParam) throws Exception {
    	return stepperMapper.getStepperGrps(defaultParam);
    }     
    public StepperGrpModel getStepperGrp(StepperCriteria defaultParam, String stepperGrpCd) throws Exception {
    	defaultParam.setStepperGrpCd(stepperGrpCd);
    	return stepperMapper.getStepperGrp(defaultParam);
    }     
	public int saveStepperGrp(List<StepperGrpModel> model) throws Exception {
		int result = 0;
		for (StepperGrpModel grp : model) {
			if (grp.getEditFlag().equals("C")) {
				result += stepperMapper.insertStepperGrp(grp);
			} else if (grp.getEditFlag().equals("U")) {
				result += stepperMapper.updateStepperGrp(grp);
			}
		}
		return result;
	}	
	public void insertStepperGrp(StepperGrpModel model) throws Exception {
		stepperMapper.insertStepperGrp(model);
	}	
	public void updateStepperGrp(StepperGrpModel model) throws Exception {
		stepperMapper.updateStepperGrp(model);
	}	
	public int deleteStepperGrp(List<StepperGrpModel> model) throws Exception {
		int result = 0;
		for (StepperGrpModel dom : model) {
			result += stepperMapper.deleteStepperGrp(dom);
		}
		return result;
	}

    public List<StepperMstModel> getStepperMsts(StepperCriteria defaultParam, String StepperGrpCd) throws Exception {
    	defaultParam.setStepperGrpCd(StepperGrpCd);
    	return stepperMapper.getStepperMsts(defaultParam);
    }    
    public StepperMstModel getStepperMst(StepperCriteria defaultParam, String StepperGrpCd, String StepperMstCd) throws Exception {
    	defaultParam.setStepperGrpCd(StepperGrpCd);
    	defaultParam.setStepperMstCd(StepperMstCd);
        return stepperMapper.getStepperMst(defaultParam);
    }    
	public int saveStepperMst(List<StepperMstModel> model) throws Exception {
		int result = 0;
		for (StepperMstModel mst : model) {
			if (mst.getEditFlag().equals("C")) {
				result += stepperMapper.insertStepperMst(mst);
			} else if (mst.getEditFlag().equals("U")) {
				result += stepperMapper.updateStepperMst(mst);
			}
		}
		return result;
	}	 
	public int saveStepperMstLang(List<StepperMstModel> model) throws Exception {
		int result = 0;
		for (StepperMstModel mst : model) {
			result += stepperMapper.updateStepperMstLang(mst);
		}
		return result;
	}
	public void updateStepperMst(StepperMstModel model) throws Exception {
		stepperMapper.updateStepperMst(model);
	}	
	public int deleteStepperMst(List<StepperMstModel> model) throws Exception {
		int result = 0;
		for (StepperMstModel mst : model) {
			result += stepperMapper.deleteStepperMst(mst);
		}
		return result;
	}
}