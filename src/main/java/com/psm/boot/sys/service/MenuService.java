package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.MenuCriteria;
import com.psm.boot.sys.mapper.MenuMapper;
import com.psm.boot.sys.model.MenuManualModel;
import com.psm.boot.sys.model.MenuModel;

@Service
@Transactional
public class MenuService {
	@Autowired
	private MenuMapper mapper;

    public List<MenuModel> getDashboards() throws Exception {
		return mapper.getDashboards();
    }

    public List<MenuModel> getMenus(MenuCriteria defaultParam) throws Exception {
		return mapper.getMenus(defaultParam);
    }
    
    public MenuModel getMenu(MenuCriteria defaultParam, String sysMenuId) throws Exception {
    	defaultParam.setSysMenuId(sysMenuId);
        return mapper.getMenu(defaultParam);
    }

	public String insertMenu(MenuModel model) throws Exception {
		return mapper.insertMenu(model) > 0 ? model.getSysMenuId() : null;
	}

	public String updateMenu(MenuModel model) throws Exception {
		return mapper.updateMenu(model) > 0 ? model.getSysMenuId() : null;
	}

	public int deleteMenu(String sysMenuId) throws Exception {
		MenuCriteria defaultParam = new MenuCriteria();
    	defaultParam.setSysMenuId(sysMenuId);
		return mapper.deleteMenu(defaultParam);
	}
    
    public MenuManualModel getMenuManual(MenuCriteria defaultParam, String sysMenuId) throws Exception {
    	defaultParam.setSysMenuId(sysMenuId);
        return mapper.getMenuManual(defaultParam);
    }

	public int insertMenuManual(MenuManualModel model) throws Exception {
		return mapper.insertMenuManual(model);
	}

	public int updateMenuManual(MenuManualModel model) throws Exception {
		return mapper.updateMenuManual(model);
	}
}