package com.psm.boot.base.security.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.base.security.model.LoginUserModel;
import com.psm.boot.base.security.model.UserInfoDeptModel;
import com.psm.boot.base.security.model.UserInfoUserModel;
import com.psm.boot.base.security.model.UserInfoVendorModel;

@DefaultConnMapper
public interface LoginUserMapper {
    public LoginUserModel getUserByLoginId(@Param("loginId") String loginId) throws Exception;
    public LoginUserModel getUserByUserId(@Param("userId") String userId) throws Exception;
    // 사용자 정보 외 필요정보 호출
    public List<UserInfoDeptModel> getUserInfoDepts() throws Exception;
    public List<UserInfoUserModel> getUserInfoUsers() throws Exception;
    public List<UserInfoVendorModel> getUserInfoVendors() throws Exception;
}
