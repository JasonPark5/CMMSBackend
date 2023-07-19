package com.psm.boot.common.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.common.model.LogModel;
import com.psm.boot.sys.controller.BatchLogCriteria;
import com.psm.boot.sys.controller.LoginLogCriteria;
import com.psm.boot.sys.model.BatchLogModel;
import com.psm.boot.sys.model.LoginLogModel;

@DefaultConnMapper
public interface LogMapper {
    int createLog(LogModel log);
    List<LoginLogModel> getLogLogins(LoginLogCriteria defaultParam);
    List<BatchLogModel> getLogBatches(BatchLogCriteria defaultParam);
}
