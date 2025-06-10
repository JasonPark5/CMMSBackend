package com.psm.boot.sys.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.base.utils.model.MailLog;

@DefaultConnMapper
public interface MailMapper {
    public int insertMailLog(MailLog log) throws Exception;
}