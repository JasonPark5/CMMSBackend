package com.psm.boot.sys.service;

import com.psm.boot.common.controller.UploadCriteria;
import com.psm.boot.common.mapper.UploadMapper;
import com.psm.boot.common.model.UploadModel;
import com.psm.boot.sys.controller.MenuCriteria;
import com.psm.boot.sys.mapper.MenuMapper;
import com.psm.boot.sys.model.MenuManualModel;
import com.psm.boot.sys.model.MenuModel;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MenuService {
	@Autowired
	private MenuMapper mapper;

	@Autowired
	private UploadMapper uploadMapper;

    public List<MenuModel> getDashboards(MenuCriteria defaultParam) throws Exception {
		return mapper.getDashboards(defaultParam);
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

    @Transactional
	public String updateMenu(MenuModel model) throws Exception {
		int result = mapper.updateMenu(model);
		int menulvl = model.getMenuLvl();
		String munuId = model.getSysMenuId();
		String useFlag = model.getUseFlag();
		// 하위메뉴 레벨/사용여부 수정
		this.updateMenuLevels(model, menulvl, useFlag);
		return result > 0 ? munuId : null;
	}
    
    // 하위메뉴 LEVEL UPDATE(재귀)
    private void updateMenuLevels(MenuModel model, int lvl, String useFlag) throws Exception {
		List<MenuModel> upmenus = mapper.getMenuLvls(model.getSysMenuId());
    	if (CollectionUtils.isNotEmpty(upmenus)) {
    		for(MenuModel modelLvl: upmenus) {
    			int nowlvl = lvl + 1;
    			modelLvl.setMenuLvl(nowlvl);
    			modelLvl.setUseFlag(useFlag);
    			mapper.updateMenuLvl(modelLvl);
    			mapper.updateMenuUseFlag(modelLvl);
    			this.updateMenuLevels(modelLvl, nowlvl, useFlag);
    		}
    	}
    }
    
	public int deleteMenu(String sysMenuId) throws Exception {
		MenuCriteria defaultParam = new MenuCriteria();
    	defaultParam.setSysMenuId(sysMenuId);
		return mapper.deleteMenu(defaultParam);
	}
    
    public MenuManualModel getMenuManual(MenuCriteria defaultParam, String sysMenuId) throws Exception {
    	defaultParam.setSysMenuId(sysMenuId);
		MenuManualModel menuManualModel = mapper.getMenuManual(defaultParam);
		if (menuManualModel.getPdfUseFlag().equals("Y")) {
			UploadCriteria uploadCriteria = new UploadCriteria();
			uploadCriteria.setTaskClassCd("MANUAL_FILE");
			uploadCriteria.setTaskKey(sysMenuId);
			UploadModel uploadModel = uploadMapper.getUploadedFileTop(uploadCriteria);
			menuManualModel.setPdfDownPath(uploadModel.getFileDownPath());
		}
        return menuManualModel;
    }

	public int insertMenuManual(MenuManualModel model) throws Exception {
		return mapper.insertMenuManual(model);
	}

	public int updateMenuManual(MenuManualModel model) throws Exception {
		return mapper.updateMenuManual(model);
	}
}