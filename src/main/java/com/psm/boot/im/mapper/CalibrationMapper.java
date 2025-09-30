package com.psm.boot.im.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.im.controller.CalibrationCriteria;
import com.psm.boot.im.model.CalibrationModel;
import org.apache.ibatis.annotations.Param;

@DefaultConnMapper
public interface CalibrationMapper {
     void insertCalibration(CalibrationModel model) throws Exception;
    void updateCalibration(@Param("calibrationId") String calibrationId,
                          @Param("item") CalibrationModel item) throws Exception;
    CalibrationModel getCalibration(String instrumentId) throws Exception;
    CalibrationModel[] getCalibrations(CalibrationCriteria params) throws Exception;
}
