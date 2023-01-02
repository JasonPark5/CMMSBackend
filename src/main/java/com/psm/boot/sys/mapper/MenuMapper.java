package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.MenuCriteria;
import com.psm.boot.sys.model.MenuManualModel;
import com.psm.boot.sys.model.MenuModel;

@DefaultConnMapper
public interface MenuMapper {
	List<MenuModel> getMenus(MenuCriteria defaultParam) throws Exception;
	MenuModel getMenu(MenuCriteria defaultParam) throws Exception;
	int insertMenu(MenuModel model) throws Exception;
	int updateMenu(MenuModel model) throws Exception;
	int deleteMenu(MenuCriteria defaultParam) throws Exception;

	MenuManualModel getMenuManual(MenuCriteria defaultParam) throws Exception;
	int insertMenuManual(MenuManualModel model) throws Exception;
	int updateMenuManual(MenuManualModel model) throws Exception;
	
	List<MenuModel> getDashboards() throws Exception;
}