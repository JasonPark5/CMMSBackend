package com.psm.boot.mdm.service;

import com.psm.boot.common.controller.UploadCriteria;
import com.psm.boot.common.mapper.UploadMapper;
import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.CommService;
import com.psm.boot.mdm.controller.UserManualCriteria;
import com.psm.boot.mdm.mapper.UserManualMapper;
import com.psm.boot.mdm.model.UserManualModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserManualService {
    @Autowired
    private UserManualMapper mapper;
    @Autowired
    private CommService commService;
    @Autowired
    private UploadMapper uploadMapper;

    public List<UserManualModel> getUserManuals() throws Exception {
        return mapper.getUserManuals();
    }

    public List<UserManualModel> getUserManualRevs(UserManualCriteria defaultParam) throws Exception {
        return mapper.getUserManualRevs(defaultParam);
    }

    public UserManualModel getUserManual(UserManualCriteria defaultParam, String userManualId) throws Exception {
        defaultParam.setUserManualId(userManualId);
        return mapper.getUserManual(defaultParam);
    }

    public void insertUserManual(UserManualModel model) throws Exception {
        if (model.getSysRevision() == 1) {
            model.setRevisionNum(commService.getRevisoinNum(""));
        }
        mapper.insertUserManual(model);
    }

    public void updateUserManual(UserManualModel model) throws Exception {
        mapper.updateUserManual(model);
    }

    public int deleteUserManual(String userManualId) throws Exception {
        UserManualCriteria model = new UserManualCriteria();
        model.setUserManualId(userManualId);
        return mapper.deleteUserManual(model);
    }

    public UserManualModel getUserManualPdf(UserManualCriteria defaultParam, String userManualId) throws Exception {
        defaultParam.setUserManualId(userManualId);
        UserManualModel userManualModel = new UserManualModel();
        UploadCriteria uploadCriteria = new UploadCriteria();
        uploadCriteria.setTaskClassCd("MANUAL_FILE");
        uploadCriteria.setTaskKey(userManualId);
        UploadModel uploadModel = uploadMapper.getUploadedFileTop(uploadCriteria);
        userManualModel.setPdfDownPath(uploadModel.getFileDownPath());
        userManualModel.setTaskKey(uploadModel.getTaskKey());
        return userManualModel;
    }
}
