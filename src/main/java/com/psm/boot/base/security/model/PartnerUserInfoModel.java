package com.psm.boot.base.security.model;

import java.util.List;

import com.psm.boot.mdm.model.VendorModel;

import lombok.Data;

@Data
public class PartnerUserInfoModel {
    public VendorModel vendor; 
    public List<UserInfoDeptModel> depts;
    public List<UserInfoUserModel> users;
    public List<UserInfoVendorModel> vendors;
}
