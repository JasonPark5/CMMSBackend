package com.psm.boot.base.security.model;

import java.util.List;

import com.psm.boot.mdm.model.DeptModel;
import com.psm.boot.mdm.model.UserModel;
import com.psm.boot.mdm.model.VendorModel;

import lombok.Data;

@Data
public class UserInfoModel {
    public UserModel user;
    public List<UserInfoDeptModel> depts;
    public List<UserInfoUserModel> users;
    public List<UserInfoVendorModel> vendors;
//    public List<String> auths;
//    public VendorUser vendor;
//    public DeptAuthGrp deptAuthGrp;
//    public List<UserAuthGrp> userAuthGrps;
}
