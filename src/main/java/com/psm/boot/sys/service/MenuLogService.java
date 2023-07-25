package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.sys.controller.MenuLogCriteria;
import com.psm.boot.sys.mapper.MenuLogMapper;
import com.psm.boot.sys.model.MenuLogModel;
@Service
public class MenuLogService {

    @Autowired
    private MenuLogMapper mapper;

    public List<MenuLogModel> getMenuLogs(MenuLogCriteria param) throws Exception {
        return mapper.getMenuLogs(param);
    }

    public List<MenuLogModel> getMenuLogStatus(MenuLogCriteria param) throws Exception {
        return mapper.getMenuLogStatus(param);
    }

    public List<MenuLogModel> getMenuLogDataStatus(MenuLogCriteria param) throws Exception {
        return mapper.getMenuLogDataStatus(param);
    }
    
    public int insertMenuLog(MenuLogModel model) throws Exception {
    	return mapper.insertMenuLog(model);
    }

}
