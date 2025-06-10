package com.psm.boot.sys.service;

import com.psm.boot.sys.controller.DefectCriteria;
import com.psm.boot.sys.mapper.DefectMapper;
import com.psm.boot.sys.model.DefectModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DefectService {
	@Autowired
	private DefectMapper DefectMapper;
	
    public List<DefectModel> getDefects(DefectCriteria defaultParam) throws Exception {
		return DefectMapper.getDefects(defaultParam);
    }

    public DefectModel getDefect(DefectCriteria defaultParam) throws Exception {
    	return DefectMapper.getDefect(defaultParam);
    }

	public void insertDefect(DefectModel model) throws Exception {
		DefectMapper.insertDefect(model);
	}

	public void updateDefect(DefectModel model) throws Exception {
		DefectMapper.updateDefect(model);
	}

	public int deleteDefect(String sysDefectId) throws Exception {
		return DefectMapper.deleteDefect(sysDefectId);
	}
}