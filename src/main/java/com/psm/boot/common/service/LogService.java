package com.psm.boot.common.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.common.mapper.LogMapper;
import com.psm.boot.common.model.LogModel;

@Service
public class LogService {
    @Autowired
    private LogMapper logMapper;

    public String createLog(LogModel log) {
        logMapper.createLog(log);
        return log.getSysComLogId();
    }
}
