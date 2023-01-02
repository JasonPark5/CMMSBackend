package com.psm.boot.mdm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.mdm.controller.DeptCriteria;
import com.psm.boot.mdm.mapper.DeptMapper;
import com.psm.boot.mdm.model.DeptModel;
import com.psm.boot.sys.mapper.AuthMapper;
import com.psm.boot.sys.model.AuthPlantModel;

@Service
public class DeptService {
	@Autowired
	private DeptMapper deptMapper;
	@Autowired
	private AuthMapper authMapper;

    public List<DeptModel> getDepts(DeptCriteria defaultParam) throws Exception {
		return deptMapper.getDepts(defaultParam);
    }
    public DeptModel getDept(DeptCriteria defaultParam, String deptCd) throws Exception {
    	defaultParam.setDeptCd(deptCd);
		return deptMapper.getDept(defaultParam);
    }
    public int checkDept(DeptCriteria defaultParam, String deptCd) throws Exception {
    	defaultParam.setDeptCd(deptCd);
        return deptMapper.checkDept(defaultParam);
    }
	@Transactional
	public void insertDept(DeptModel model) throws Exception {
		deptMapper.insertDept(model);

		AuthPlantModel _model = new AuthPlantModel();
		_model.setAuthType("D");
		_model.setAuthId(model.getDeptCd());
		_model.setPlantCd(model.getPlantCd());
		authMapper.insertAuthPlant(_model);
	}	
	public void updateDept(DeptModel model) throws Exception {
		deptMapper.updateDept(model);
	}	
	@Transactional
	public int deleteDept(String deptCd) throws Exception {
		DeptModel model = new DeptModel();
		model.setDeptCd(deptCd);
		
		AuthPlantModel _model = new AuthPlantModel();
		_model.setAuthType("D");
		_model.setAuthId(model.getDeptCd());
		authMapper.deleteAuthPlant(_model);
		return deptMapper.deleteDept(model);
	}

}
