package com.psm.boot.im.service;

import com.psm.boot.base.security.auth.IAuthenticationFacade;
import com.psm.boot.im.controller.CalibrationCriteria;
import com.psm.boot.im.mapper.CalibrationMapper;
import com.psm.boot.im.model.CalibrationModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CalibrationService {
    @Autowired
    private CalibrationMapper calibrationMapper;
    @Autowired
    private IAuthenticationFacade authenticationFacade;


    public String insertCalibration(CalibrationModel model) throws Exception {
        String userId = authenticationFacade.getUserName("");
        model.setRegUserId(userId);
        calibrationMapper.insertCalibration(model);

        return model.getCalibrationId();
    }

    public void updateCalibration(CalibrationModel model) throws Exception {
        String userId = authenticationFacade.getUserName("");
        model.setChgUserId(userId);
        calibrationMapper.updateCalibration(model);
    }

    public CalibrationModel getCalibration(String calibrationId) throws Exception {
        return calibrationMapper.getCalibration(calibrationId);
    }

    public List<CalibrationModel> getCalibrations(CalibrationCriteria params) throws Exception {
        return calibrationMapper.getCalibrations(params);
    }
    public void deleteCalibration(String calibrationId) throws Exception {
        calibrationMapper.deleteCalibration(calibrationId);
    }

}
