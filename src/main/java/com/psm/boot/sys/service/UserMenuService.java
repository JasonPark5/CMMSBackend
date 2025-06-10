package com.psm.boot.sys.service;

import com.psm.boot.base.utils.EnviromentVal;
import com.psm.boot.sys.controller.AuthCriteria;
import com.psm.boot.sys.controller.UserMenuCriteria;
import com.psm.boot.sys.mapper.UserMenuMapper;
import com.psm.boot.sys.model.AuthMenuModel;
import com.psm.boot.sys.model.EnvSetMstModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserMenuService {
    @Autowired
    private UserMenuMapper userMenuMapper;
    @Autowired
    private AuthService authService;
	@Autowired
	private EnvSetMstService envSetMstService;

    public List<AuthMenuModel> getUserMenus(String empNo, UserMenuCriteria defaultParam) throws Exception {
    	defaultParam.setEmpNo(empNo);
    	AuthCriteria _cre = new AuthCriteria();
    	_cre.setDeviceTypeCd(defaultParam.getDeviceTypeCd());
    	if (!defaultParam.getDeviceTypeCd().equals("V")) {
    		_cre.setSysAuthGrpIds(userMenuMapper.getUserAuths(defaultParam));
    	}
    	_cre.setLang(defaultParam.getLang());
    	_cre.setEmpNo(empNo);
    	
    	String menuViewMethod = new String("");
    	EnvSetMstModel menuEnv = envSetMstService.getEnvSetMst(EnviromentVal.MENU_VIEW_METHOD);
    	if (menuEnv != null) {
    		menuViewMethod = menuEnv.getAttrVal01();
    	} else {
    		menuViewMethod = "default";
    	}
    	_cre.setMenuViewMethod(menuViewMethod);
    	
        return authService.getAuthMenus(_cre, "Y");
    }
}
