package com.psm.boot.im.mapper;
import com.psm.boot.im.controller.InstrumentCriteria;
import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.im.model.InstrumentModel;

@DefaultConnMapper
public interface InstrumentMapper {
    int checkInstrumentSerial(String instrumentSerial) throws Exception;
    void insertInstrument(InstrumentModel model) throws Exception;
    void updateInstrument(InstrumentModel item) throws Exception;
    int deleteInstrument(String instrumentId) throws Exception;
    InstrumentModel getInstrument(String instrumentId) throws Exception;
    InstrumentModel[] getInstruments(InstrumentCriteria params) throws Exception;

}
