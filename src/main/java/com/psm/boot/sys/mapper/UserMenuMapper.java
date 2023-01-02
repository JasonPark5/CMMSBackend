package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.UserMenuCriteria;
import com.psm.boot.sys.model.UserMenuModel;

@DefaultConnMapper
public interface UserMenuMapper {
    public List<UserMenuModel> getUserMenus(UserMenuCriteria defaultParam) throws Exception;
    public String[] getUserAuths(UserMenuCriteria defaultParam) throws Exception;
    public List<UserMenuModel> getDefaultUserMenus(UserMenuCriteria defaultParam) throws Exception;
}
