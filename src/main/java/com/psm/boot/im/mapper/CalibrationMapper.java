package com.psm.boot.im.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.im.controller.CalibrationCriteria;
import com.psm.boot.im.model.CalibrationModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface CalibrationMapper {
    void insertCalibration(CalibrationModel model) throws Exception;
    void updateCalibration(CalibrationModel item) throws Exception;
    CalibrationModel getCalibration(String instrumentId) throws Exception;
    List<CalibrationModel> getCalibrations(CalibrationCriteria params) throws Exception;
    void deleteCalibrationHistoryByInstrumentId(String instrumentId) throws Exception;
    void deleteCalibration(String calibrationId) throws Exception;
}
