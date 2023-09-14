package com.psm.boot.sys.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.sys.controller.AuthCriteria;
import com.psm.boot.sys.mapper.AuthMapper;
import com.psm.boot.sys.model.AuthDeptModel;
import com.psm.boot.sys.model.AuthGrpModel;
import com.psm.boot.sys.model.AuthMenuAddModel;
import com.psm.boot.sys.model.AuthMenuModel;
import com.psm.boot.sys.model.AuthPlantModel;
import com.psm.boot.sys.model.AuthUserModel;

@Service
@Transactional
public class AuthService {
	@Autowired
	private AuthMapper mapper;

	// 권한그룹관리
    public List<AuthGrpModel> getAuthGrps(AuthCriteria defaultParam) throws Exception {
		return mapper.getAuthGrps(defaultParam);
    }    
    public AuthGrpModel getAuthGrp(AuthCriteria defaultParam, String sysAuthGrpId) throws Exception {
    	defaultParam.setSysAuthGrpId(sysAuthGrpId);
        return mapper.getAuthGrp(defaultParam);
    }
	public int insertAuthGrp(AuthGrpModel model) throws Exception {
		return mapper.insertAuthGrp(model);
	}
	public int updateAuthGrp(AuthGrpModel model) throws Exception {
		return mapper.updateAuthGrp(model);
	}
	public int deleteAuthGrp(String sysAuthGrpId) throws Exception {
		AuthCriteria defaultParam = new AuthCriteria();
    	defaultParam.setSysAuthGrpId(sysAuthGrpId);
		return mapper.deleteAuthGrp(defaultParam);
	}

	// 권한그룹별 메뉴
    public List<AuthMenuModel> getAuthMenus(AuthCriteria defaultParam, String loginFlag) throws Exception {
    	Map<String, Object> criteria = new HashMap<String, Object>();
    	criteria.put("lang", defaultParam.getLang());
    	criteria.put("empNo", defaultParam.getEmpNo());
		criteria.put("menuViewMethod", defaultParam.getMenuViewMethod());
    	if (!StringUtil.isEmpty(defaultParam.getDeviceTypeCd())) {
        	criteria.put("sysAuthGrpIds", defaultParam.getSysAuthGrpIds());
        	criteria.put("loginFlag", loginFlag);
    		return treeConvertMenu(mapper.getAuthMenus(criteria));
    	} else {
        	criteria.put("sysAuthGrpIds", defaultParam.getSysAuthGrpIds());
        	criteria.put("loginFlag", loginFlag);
    		return treeConvertMenu(mapper.getAuthMenus(criteria));
    	}
    }  
    private List<AuthMenuModel> treeConvertMenu(List<AuthMenuModel> menuList) {
    	if (menuList.size() > 0) {

            Map<String, AuthMenuModel> menuMap = new HashMap<>();
            if (menuList != null && menuList.size() > 0) {
                menuMap.clear();
                menuMap.put("0000000000", new AuthMenuModel());
                for (AuthMenuModel item : menuList) {
                	menuMap.put(item.getSysMenuId(), item);
                }
                AuthMenuModel parent = new AuthMenuModel();
                for (AuthMenuModel item : menuList) {
            		parent = menuMap.get(item.getUpMenuId());
                    if (parent != null) {
                        parent.addChild(item);
                    }
                }
            }
            List<AuthMenuModel> list = new ArrayList<>();
            for(AuthMenuModel item : menuMap.get("0000000000").getNodes()) {
            	list.add(item);
            	if (item.getNodes().size() > 0) {
                	for(AuthMenuModel item2 : item.getNodes()) {
                		list.add(item2);
                    	if (item2.getNodes().size() > 0) {
                        	for(AuthMenuModel item3 : item2.getNodes()) {
                        		list.add(item3);
                            	if (item3.getNodes().size() > 0) {
                                	for(AuthMenuModel item4 : item3.getNodes()) {
                                		list.add(item4);
                                	}
                            	}
                        	}
                    	}
                	}
            	}
            }
            List<AuthMenuModel> rtnlist = new ArrayList<>();
            for(AuthMenuModel item: list) {
            	item.setNodes(null);
            	rtnlist.add(item);
            }
            return rtnlist;
    	} else {
            List<AuthMenuModel> rtnlist = new ArrayList<>();
            return rtnlist;
    	}
        //return list.stream().filter(t->t.getMenuSortStr() == "Y" || StringUtil.isNotEmpty(t.getSysAuthGrpId())).collect(Collectors.toList());
    }
	@Transactional
	public int saveAuthMenu(List<AuthMenuModel> model) throws Exception {
		int result = 0;
		for (AuthMenuModel dom : model) {
			if (dom.getEditFlag().equals("U")) {
				result += mapper.updateAuthMenu(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int addAuthMenu(AuthMenuAddModel model) throws Exception {
		int result = 0;
		if (model.getExistMenu().length > 0) {
	    	Map<String, Object> criteria = new HashMap<String, Object>();
	    	criteria.put("sysAuthGrpId", model.getSysAuthGrpId());
	    	criteria.put("sysAuthMenus", model.getExistMenu());
	    	mapper.deleteAuthMenuByNotExist(criteria);
		} else {
			mapper.deleteAuthMenuByAuthGrpId(model.getSysAuthGrpId());
		}
		if (model.getNewMenu().length > 0) {
			for(String menuId : model.getNewMenu()) {
				AuthMenuModel dom = new AuthMenuModel();
				dom.setSysAuthGrpId(model.getSysAuthGrpId());
				dom.setSysMenuId(menuId);
				dom.setUserWriteFlag("N");
				dom.setDeptWriteFlag("N");
				result += mapper.insertAuthMenu(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteAuthMenu(List<AuthMenuModel> model) throws Exception {
		int result = 0;
		for (AuthMenuModel dom : model) {
			result += mapper.deleteAuthMenu(dom);
		}
		return result;
	}

	// 권한그룹별 부서
    public List<AuthDeptModel> getAuthDepts(AuthCriteria defaultParam) throws Exception {
		return mapper.getAuthDepts(defaultParam);
    }  
	@Transactional
	public int insertAuthDept(List<AuthDeptModel> model) throws Exception {
		int result = 0;
		for (AuthDeptModel dom : model) {
			result += mapper.insertAuthDept(dom);
		}
		return result;
	}	
	@Transactional
	public int deleteAuthDept(List<AuthDeptModel> model) throws Exception {
		int result = 0;
		for (AuthDeptModel dom : model) {
			result += mapper.deleteAuthDept(dom);
		}
		return result;
	}

	// 권한그룹별 사용자
    public List<AuthUserModel> getAuthUsers(AuthCriteria defaultParam) throws Exception {
		return mapper.getAuthUsers(defaultParam);
    }  
	@Transactional
	public int insertAuthUser(List<AuthUserModel> model) throws Exception {
		int result = 0;
		for (AuthUserModel dom : model) {
			result += mapper.insertAuthUser(dom);
		}
		return result;
	}	
	@Transactional
	public int deleteAuthUser(List<AuthUserModel> model) throws Exception {
		int result = 0;
		for (AuthUserModel dom : model) {
			result += mapper.deleteAuthUser(dom);
		}
		return result;
	}

	// 부서별 권한
    public List<AuthDeptModel> getDeptAuths(AuthCriteria defaultParam) throws Exception {
		return mapper.getDeptAuths(defaultParam);
    }  
	@Transactional
	public int insertDeptAuth(List<AuthDeptModel> model) throws Exception {
		int result = 0;
		for (AuthDeptModel dom : model) {
			mapper.deleteDeptAuth(dom);
			if (StringUtil.isNotEmpty(dom.getSysAuthGrpId())) {
				String[] sysAuthGrpIds = dom.getSysAuthGrpId().split(",");
				if (sysAuthGrpIds.length > 0) {
					for(String sysAuthGrpId: sysAuthGrpIds) {
						AuthDeptModel _model = new AuthDeptModel();
						_model.setSysAuthGrpId(sysAuthGrpId);
						_model.setDeptCd(dom.getDeptCd());
						result += mapper.insertAuthDept(_model);
					}
				}
			}
		}
		return result;
	}	

	// 사용자별 권한
    public List<AuthUserModel> getUserAuths(AuthCriteria defaultParam) throws Exception {
		return mapper.getUserAuths(defaultParam);
    }  
	@Transactional
	public int insertUserAuth(List<AuthUserModel> model) throws Exception {
		int result = 0;
		for (AuthUserModel dom : model) {
			mapper.deleteUserAuth(dom);
			if (StringUtil.isNotEmpty(dom.getSysAuthGrpId())) {
				String[] sysAuthGrpIds = dom.getSysAuthGrpId().split(",");
				if (sysAuthGrpIds.length > 0) {
					for(String sysAuthGrpId: sysAuthGrpIds) {
						AuthUserModel _model = new AuthUserModel();
						_model.setSysAuthGrpId(sysAuthGrpId);
						_model.setUserId(dom.getUserId());
						result += mapper.insertAuthUser(_model);
					}
				}
			}
		}
		return result;
	}	

	// 부서별 사업장권한
    public List<AuthPlantModel> getDeptPlants(AuthCriteria defaultParam) throws Exception {
		return mapper.getDeptPlants(defaultParam);
    } 
	// 사용자별 사업장권한
    public List<AuthPlantModel> getUserPlants(AuthCriteria defaultParam) throws Exception {
		return mapper.getUserPlants(defaultParam);
    } 
	@Transactional
	public int insertAuthPlant(List<AuthPlantModel> model) throws Exception {
		int result = 0;
		for (AuthPlantModel dom : model) {
			mapper.deleteAuthPlant(dom);
			if (StringUtil.isNotEmpty(dom.getPlantCds())) {
				String[] plantCds = dom.getPlantCds().split(",");
				if (plantCds.length > 0) {
					for(String _plantCds: plantCds) {
						AuthPlantModel _model = new AuthPlantModel();
						_model.setAuthType(dom.getAuthType());
						_model.setAuthId(dom.getAuthId());
						_model.setPlantCd(_plantCds);
						result += mapper.insertAuthPlant(_model);
					}
				}
			}
		}
		return result;
	}	
}