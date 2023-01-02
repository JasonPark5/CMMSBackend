package com.psm.boot.common.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class UploadCriteria extends ParamModel {
    public String taskClassCd;
    public String taskKey;
    public String sysAttachFileId;

    public UploadCriteria() {
    }
    
    public UploadCriteria(String sysAttachFileId) {
    	this.sysAttachFileId = sysAttachFileId;
    }
    
    public UploadCriteria(String taskClassCd, String taskKey) {
    	this.taskClassCd = taskClassCd;
    	this.taskKey = taskKey;
    }
}
