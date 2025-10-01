package com.psm.boot.im.mapper;
import com.psm.boot.im.controller.InstrumentCriteria;
import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.im.model.InstrumentModel;

import java.util.List;

@DefaultConnMapper
public interface InstrumentMapper {
    int checkInstrumentSerial(String instrumentSerial) throws Exception;
    void insertInstrument(InstrumentModel model) throws Exception;
    void updateInstrument(InstrumentModel item) throws Exception;
    int deleteInstrument(String instrumentId) throws Exception;
    InstrumentModel getInstrument(String instrumentId) throws Exception;
    List<InstrumentModel> getInstruments(InstrumentCriteria params) throws Exception;

}
