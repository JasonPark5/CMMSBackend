package com.psm.boot.mdm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.mdm.controller.FuncLocationCriteria;
import com.psm.boot.mdm.mapper.FuncLocationMapper;
import com.psm.boot.mdm.model.FuncLocationModel;

@Service
public class FuncLocationService {
	@Autowired
	private FuncLocationMapper funcLocationMapper;

    public List<FuncLocationModel> getFuncLocations(FuncLocationCriteria defaultParam) throws Exception {
		return funcLocationMapper.getFuncLocations(defaultParam);
    }
    public FuncLocationModel getFuncLocation(FuncLocationCriteria defaultParam) throws Exception {
		return funcLocationMapper.getFuncLocation(defaultParam);
    }
	@Transactional
	public void insertFuncLocation(FuncLocationModel model) throws Exception {
		funcLocationMapper.insertFuncLocation(model);
	}	
	@Transactional
	public void updateFuncLocation(FuncLocationModel model) throws Exception {
		funcLocationMapper.updateFuncLocation(model);
	}	
	@Transactional
	public int deleteFuncLocation(String funcLocationCd) throws Exception {
		FuncLocationModel model = new FuncLocationModel();
		model.setFuncLocationCd(funcLocationCd);
		return funcLocationMapper.deleteFuncLocation(model);
	}

}
