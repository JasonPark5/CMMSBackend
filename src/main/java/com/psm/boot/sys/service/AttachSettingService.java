package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.AttachSettingCriteria;
import com.psm.boot.sys.mapper.AttachSettingMapper;
import com.psm.boot.sys.model.AttachSettingModel;

@Service
@Transactional
public class AttachSettingService {
	@Autowired
	private AttachSettingMapper attachSettingMapper;

    public List<AttachSettingModel> selectAttachSettingList(AttachSettingCriteria defaultParam) throws Exception {
		return attachSettingMapper.selectAttachSettingList(defaultParam);
    }
    
    public AttachSettingModel selectAttachSetting(AttachSettingCriteria defaultParam, String taskClassCd) throws Exception {
        return attachSettingMapper.selectAttachSetting(defaultParam);
    }

    public int checkTaskClassCd(AttachSettingCriteria defaultParam, String taskClassCd) throws Exception {
    	defaultParam.setTaskClassCd(taskClassCd);
        return attachSettingMapper.checkTaskClassCd(defaultParam);
    }
    
	public void insertAttachSetting(AttachSettingModel model) throws Exception {
		attachSettingMapper.insertAttachSetting(model);
	}
	
	public void updateAttachSetting(AttachSettingModel model) throws Exception {
		attachSettingMapper.updateAttachSetting(model);
	}
	
	public int deleteAttachSetting(String taskClassCd) throws Exception {
		AttachSettingCriteria defaultParam = new AttachSettingCriteria();
    	defaultParam.setTaskClassCd(taskClassCd);
		return attachSettingMapper.deleteAttachSetting(defaultParam);
	}
}