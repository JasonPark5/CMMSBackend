package com.psm.boot.base.security.mapper;

import java.util.List;

import javax.xml.bind.ValidationException;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.base.security.model.LoginLog;
import com.psm.boot.base.security.model.SearchCond;

@DefaultConnMapper
public interface LoginLogMapper {
    public List<LoginLog> getLoginLogs(@Param("cond") SearchCond cond);

    public Integer createLoginLog(LoginLog loginLog) throws ValidationException;

    public void updateLoginLog(@Param("userId") String userId) throws Exception;
}
