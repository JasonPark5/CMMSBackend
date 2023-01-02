package com.psm.boot.common.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.common.controller.UploadCriteria;
import com.psm.boot.common.model.UploadModel;

@DefaultConnMapper
public interface UploadMapper {
	List<UploadModel> getUploadedFiles(UploadCriteria defaultParam) throws Exception;
	UploadModel getUploadedFile(UploadCriteria defaultParam) throws Exception;
	UploadModel getUploadedFileTop(UploadCriteria defaultParam) throws Exception;
	int insertUploadFile(UploadModel upload) throws Exception;
	int updateUploadFile(UploadModel upload) throws Exception;
	int updateTaskKeyForTable(UploadModel upload) throws Exception;
	int deleteFile(@Param("sysAttachFileId") String sysAttachFileId) throws Exception;
	int deleteFiles(@Param("taskKey") String taskKey, @Param("taskClassCd") String taskClassCd) throws Exception;
}
