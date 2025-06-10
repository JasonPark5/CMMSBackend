package com.psm.boot.sys.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.MenuLogCriteria;
import com.psm.boot.sys.model.MenuLogModel;

import java.util.List;

@DefaultConnMapper
public interface MenuLogMapper {
    public List<MenuLogModel> getMenuLogs(MenuLogCriteria param) throws Exception;
    public List<MenuLogModel> getMenuLogStatus(MenuLogCriteria param) throws Exception;
    public List<MenuLogModel> getMenuLogDataStatus(MenuLogCriteria param) throws Exception;
    public int insertMenuLog(MenuLogModel model) throws Exception;

}
