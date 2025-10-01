package com.psm.boot.im.service;

import com.psm.boot.base.security.auth.IAuthenticationFacade;
import com.psm.boot.im.controller.InstrumentCriteria;
import com.psm.boot.im.mapper.InstrumentMapper;
import com.psm.boot.im.model.InstrumentModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;  import java.util.Map;

@Service
public class InstrumentService {
	@Autowired
	private InstrumentMapper instrumentMapper;
    @Autowired
    private IAuthenticationFacade authenticationFacade;


    public int checkInstrumentSerial(String instrumentSerial) throws Exception {
        return instrumentMapper.checkInstrumentSerial(instrumentSerial);
    }

    public String insertInstrument(InstrumentModel model) throws Exception {
        String userId = authenticationFacade.getUserName("");
        model.setRegUserId(userId);
        instrumentMapper.insertInstrument(model);

        return model.getInstrumentId();
    }

    public String updateInstrument(InstrumentModel model) throws Exception {
        String userId = authenticationFacade.getUserName("");
        model.setChgUserId(userId);
        instrumentMapper.updateInstrument(model);
        return model.getInstrumentId();
    }

    public InstrumentModel getInstrument(String instrumentId) throws Exception {
        return instrumentMapper.getInstrument(instrumentId);
    }

    public InstrumentModel[] getInstruments(InstrumentCriteria params) throws Exception {
        return instrumentMapper.getInstruments(params);
    }
    public int deleteInstrument(String instrumentId) throws Exception {
        return instrumentMapper.deleteInstrument(instrumentId);
    }
}
