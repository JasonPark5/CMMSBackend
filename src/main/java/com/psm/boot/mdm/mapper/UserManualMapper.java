package com.psm.boot.mdm.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.UserManualCriteria;
import com.psm.boot.mdm.model.UserManualModel;

import java.util.List;

@DefaultConnMapper
public interface UserManualMapper {
    List<UserManualModel> getUserManuals() throws Exception;
    List<UserManualModel> getUserManualRevs(UserManualCriteria criteria) throws Exception;
    UserManualModel getUserManual(UserManualCriteria defaultParam) throws Exception;
    int insertUserManual(UserManualModel model) throws Exception;
    int updateUserManual(UserManualModel model) throws Exception;
    int deleteUserManual(UserManualCriteria defaultParam) throws Exception;
}
