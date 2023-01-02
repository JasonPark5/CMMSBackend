package com.psm.boot.common.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.common.model.LogModel;

@DefaultConnMapper
public interface LogMapper {
    int createLog(LogModel log);
}
