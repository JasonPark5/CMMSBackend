package com.psm.boot.mdm.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.UserCriteria;
import com.psm.boot.mdm.model.UserModel;

@DefaultConnMapper
public interface UserMapper {
	List<UserModel> getUsers(UserCriteria userCriteria) throws Exception;
	UserModel getUser(UserCriteria userCriteria) throws Exception;
	int checkLoginId(UserCriteria defaultParam) throws Exception;
	int insertUser(UserModel model) throws Exception;
	int updateUser(UserModel model) throws Exception;
	int deleteUser(UserModel model) throws Exception;

	String getFindUserId(UserCriteria userCriteria) throws Exception;
	UserModel getFindUser(UserCriteria userCriteria) throws Exception;

	UserModel checkLoginPw(UserCriteria userCriteria) throws Exception;
	UserModel checkLoginPwInit(UserCriteria userCriteria) throws Exception;
	
	int updateUserPw(UserModel model) throws Exception;
	
	int updateUserPwDate(UserModel model) throws Exception;
	
	int updateUserPwdReset(UserModel model) throws Exception;

	int updateCycleUser(UserModel model) throws Exception;
}
