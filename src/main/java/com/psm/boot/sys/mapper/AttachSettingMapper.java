package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.AttachSettingCriteria;
import com.psm.boot.sys.model.AttachSettingModel;

@DefaultConnMapper
public interface AttachSettingMapper {
	List<AttachSettingModel> selectAttachSettingList(AttachSettingCriteria defaultParam) throws Exception;
	AttachSettingModel selectAttachSetting(AttachSettingCriteria defaultParam) throws Exception;
    int checkTaskClassCd(AttachSettingCriteria defaultParam) throws Exception;
	int insertAttachSetting(AttachSettingModel attachsetting) throws Exception;
	int updateAttachSetting(AttachSettingModel attachsetting) throws Exception;
	int deleteAttachSetting(AttachSettingCriteria defaultParam) throws Exception;
}