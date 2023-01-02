package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.BatchSettingCriteria;
import com.psm.boot.sys.mapper.BatchSettingMapper;
import com.psm.boot.sys.model.BatchSettingModel;

@Service
@Transactional
public class BatchSettingService {
	@Autowired
	private BatchSettingMapper batchSettingMapper;

    public List<BatchSettingModel> getBatchSettings(BatchSettingCriteria defaultParam) throws Exception {
		return batchSettingMapper.getBatchSettings(defaultParam);
    }
    
    public BatchSettingModel getBatchSetting(BatchSettingCriteria defaultParam, String batchId) throws Exception {
    	defaultParam.setBatchId(batchId);
    	return batchSettingMapper.getBatchSetting(defaultParam);
    }

    public int checkBatchClassName(BatchSettingCriteria defaultParam, String batchClassName) throws Exception {
    	defaultParam.setBatchClassName(batchClassName);
    	return batchSettingMapper.checkBatchClassName(defaultParam);
    }
    
	public void insertBatchSetting(BatchSettingModel model) throws Exception {
		batchSettingMapper.insertBatchSetting(model);
	}
	
	public void updateBatchSetting(BatchSettingModel model) throws Exception {
		batchSettingMapper.updateBatchSetting(model);
	}
	
	public int deleteBatchSetting(String batchId) throws Exception {
		BatchSettingCriteria defaultParam = new BatchSettingCriteria();
    	defaultParam.setBatchId(batchId);
		return batchSettingMapper.deleteBatchSetting(defaultParam);
	}
}