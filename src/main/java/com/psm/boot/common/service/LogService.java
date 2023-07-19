package com.psm.boot.common.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.common.mapper.LogMapper;
import com.psm.boot.common.model.LogModel;
import com.psm.boot.sys.controller.BatchLogCriteria;
import com.psm.boot.sys.controller.LoginLogCriteria;
import com.psm.boot.sys.model.BatchLogModel;
import com.psm.boot.sys.model.LoginLogModel;

@Service
public class LogService {
    @Autowired
    private LogMapper logMapper;

    public String createLog(LogModel log) {
        logMapper.createLog(log);
        return log.getSysComLogId();
    }

    public List<LoginLogModel> getLogLogins(LoginLogCriteria defaultParam) throws Exception {
        return logMapper.getLogLogins(defaultParam);
    }

    public List<BatchLogModel> getLogBatches(BatchLogCriteria defaultParam) throws Exception {
        return logMapper.getLogBatches(defaultParam);
    }
}
