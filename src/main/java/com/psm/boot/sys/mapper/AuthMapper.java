package com.psm.boot.sys.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.AuthCriteria;
import com.psm.boot.sys.model.AuthDeptModel;
import com.psm.boot.sys.model.AuthGrpModel;
import com.psm.boot.sys.model.AuthMenuModel;
import com.psm.boot.sys.model.AuthPlantModel;
import com.psm.boot.sys.model.AuthUserModel;

@DefaultConnMapper
public interface AuthMapper {
	// 권한그룹관리
	List<AuthGrpModel> getAuthGrps(AuthCriteria defaultParam) throws Exception;
	AuthGrpModel getAuthGrp(AuthCriteria defaultParam) throws Exception;
	int insertAuthGrp(AuthGrpModel model) throws Exception;
	int updateAuthGrp(AuthGrpModel model) throws Exception;
	int deleteAuthGrp(AuthCriteria defaultParam) throws Exception;

	// 권한그룹별 메뉴
	List<AuthMenuModel> getAuthMenus(Map<String, Object> criteria) throws Exception;
	int addAuthMenu(AuthMenuModel model) throws Exception;
	int insertAuthMenu(AuthMenuModel model) throws Exception;
	int updateAuthMenu(AuthMenuModel model) throws Exception;
	int deleteAuthMenu(AuthMenuModel model) throws Exception;
	int deleteAuthMenuByAuthGrpId(@Param("sysAuthGrpId") String sysAuthGrpId) throws Exception;
	int deleteAuthMenuByNotExist(Map<String, Object> criteria) throws Exception;

	// 권한그룹별 부서
	List<AuthDeptModel> getAuthDepts(AuthCriteria defaultParam) throws Exception;
	int insertAuthDept(AuthDeptModel model) throws Exception;
	int deleteAuthDept(AuthDeptModel model) throws Exception;

	// 권한그룹별 사용자
	List<AuthUserModel> getAuthUsers(AuthCriteria defaultParam) throws Exception;
	int insertAuthUser(AuthUserModel model) throws Exception;
	int deleteAuthUser(AuthUserModel model) throws Exception;

	// 부서별 권한
	List<AuthDeptModel> getDeptAuths(AuthCriteria defaultParam) throws Exception;
	int deleteDeptAuth(AuthDeptModel model) throws Exception;

	// 사용자별 권한
	List<AuthUserModel> getUserAuths(AuthCriteria defaultParam) throws Exception;
	int deleteUserAuth(AuthUserModel model) throws Exception;

	// 부서/사용자별 사업장권한
	int insertAuthPlant(AuthPlantModel model) throws Exception;
	int deleteAuthPlant(AuthPlantModel model) throws Exception;
	// 부서별 사업장권한
	List<AuthPlantModel> getDeptPlants(AuthCriteria defaultParam) throws Exception;
	// 사용자별 사업장권한
	List<AuthPlantModel> getUserPlants(AuthCriteria defaultParam) throws Exception;
}