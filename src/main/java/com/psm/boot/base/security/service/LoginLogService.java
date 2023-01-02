package com.psm.boot.base.security.service;

import java.util.List;

import javax.xml.bind.ValidationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.security.mapper.LoginLogMapper;
import com.psm.boot.base.security.model.LoginLog;
import com.psm.boot.base.security.model.SearchCond;

@Service
@Transactional
public class LoginLogService {

    @Autowired
    private LoginLogMapper loginLogMapper;

    public List<LoginLog> getLoginLogs(SearchCond cond) {
        return loginLogMapper.getLoginLogs(cond);
    }

    public Integer createLoginLog(LoginLog loginLog) throws ValidationException {
        return loginLogMapper.createLoginLog(loginLog);
    }

    public void updateLoginLog(String userId) throws Exception {
        loginLogMapper.updateLoginLog(userId);
    }
}
