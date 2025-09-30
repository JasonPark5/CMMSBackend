package com.psm.boot.im.service;

import com.psm.boot.base.security.auth.IAuthenticationFacade;
import com.psm.boot.im.controller.CalibrationCriteria;
import com.psm.boot.im.mapper.CalibrationMapper;
import com.psm.boot.im.model.CalibrationModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CalibrationService {
    @Autowired
    private CalibrationMapper instrumentMapper;
    @Autowired
    private IAuthenticationFacade authenticationFacade;


    public String insertCalibration(CalibrationModel model) throws Exception {
        String userId = authenticationFacade.getUserName("");
        model.setRegUserId(userId);
        instrumentMapper.insertCalibration(model);

        return model.getCalibrationId();
    }

    public void updateCalibration(String calibrationId, CalibrationModel model) throws Exception {
        String userId = authenticationFacade.getUserName("");
        model.setChgUserId(userId);
        instrumentMapper.updateCalibration(calibrationId, model);
    }

    public CalibrationModel getCalibration(String calibrationId) throws Exception {
        return instrumentMapper.getCalibration(calibrationId);
    }

    public CalibrationModel[] getCalibrations(CalibrationCriteria params) throws Exception {
        return instrumentMapper.getCalibrations(params);
    }
}
