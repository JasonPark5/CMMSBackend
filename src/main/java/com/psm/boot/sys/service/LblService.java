package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.LblCriteria;
import com.psm.boot.sys.mapper.LblMapper;
import com.psm.boot.sys.model.LblDtlModel;
import com.psm.boot.sys.model.LblMstModel;

@Service
@Transactional
public class LblService {
	@Autowired
	private LblMapper lblMapper;
	@Autowired
	private LangService langService;

    public List<LblMstModel> selectLblMstList(LblCriteria defaultParam) throws Exception {
		return lblMapper.selectLblMstList(defaultParam);
    }
	public int saveLblMst(List<LblMstModel> model) throws Exception {
		int result = 0;
		for (LblMstModel grp : model) {
			if (grp.getEditFlag().equals("C")) {
				result += lblMapper.insertLblMst(grp);
			} else if (grp.getEditFlag().equals("U")) {
				result += lblMapper.updateLblMst(grp);
			}
		}
		return result;
	}
	public int deleteLblMst(List<LblMstModel> model) throws Exception {
		int result = 0;
		for (LblMstModel mst : model) {
			result += lblMapper.deleteLblMst(mst);
		}
		return result;
	}
	
    public List<LblDtlModel> selectLblDtlList(LblCriteria defaultParam, String mstCd) throws Exception {
    	defaultParam.setMstCd(mstCd);
		return lblMapper.selectLblDtlList(defaultParam);
    }
    public LblDtlModel selectLblDtl(LblCriteria defaultParam, String lblCd) throws Exception {
    	defaultParam.setLblCd(lblCd);
        return lblMapper.selectLblDtl(defaultParam);
    }
	public void insertLblDtl(LblDtlModel model) throws Exception {
		lblMapper.insertLblDtl(model);
		langService.genLangJson();
	}
	public void updateLblDtl(LblDtlModel model) throws Exception {
		lblMapper.updateLblDtl(model);
		langService.genLangJson();
	}
	public int deleteLblDtl(String lblCd) throws Exception {
		LblCriteria defaultParam = new LblCriteria();
    	defaultParam.setLblCd(lblCd);
		lblMapper.deleteLblDtl(defaultParam);
		langService.genLangJson();
		return 1;
	}
}