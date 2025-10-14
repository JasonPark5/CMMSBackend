package com.psm.boot.im.service;

import com.psm.boot.base.security.auth.IAuthenticationFacade;
import com.psm.boot.im.controller.InstrumentCriteria;
import com.psm.boot.im.mapper.CalibrationMapper;
import com.psm.boot.im.mapper.InstrumentMapper;
import com.psm.boot.im.model.InstrumentModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Objects;

@Service
public class InstrumentService {
	@Autowired
	private InstrumentMapper instrumentMapper;
    @Autowired
    private CalibrationMapper calibrationMapper;
    @Autowired
    private IAuthenticationFacade authenticationFacade;


    public int checkInstrumentSerial(String instrumentId, String  newSerial) throws Exception {
        // 신규 등록
        if (instrumentId.equals("new")) return instrumentMapper.checkInstrumentSerial(newSerial);

        // 수정
        // (수정할 계측기 serial과 새로 입력한 serial이 같으면 중복 체크 x)
        InstrumentModel currentModel = instrumentMapper.getInstrument((instrumentId));
        String currentSerial = currentModel.getInstrumentSerial();
        if (Objects.equals(currentSerial, newSerial)) return 0;

        return instrumentMapper.checkInstrumentSerial(newSerial);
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

    public List<InstrumentModel> getInstruments(InstrumentCriteria params) throws Exception {
        return instrumentMapper.getInstruments(params);
    }

    @Transactional
    public void deleteInstrument(String instrumentId) throws Exception {
        instrumentMapper.deleteInstrument(instrumentId);
        // 관련된 검교정 내역 삭제
        calibrationMapper.deleteCalibrationHistoryByInstrumentId(instrumentId);
    }
}
