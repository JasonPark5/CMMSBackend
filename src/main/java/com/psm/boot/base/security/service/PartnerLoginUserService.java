package com.psm.boot.base.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.security.mapper.PartnerLoginUserMapper;
import com.psm.boot.base.security.model.PartnerLoginUserModel;
import com.psm.boot.base.security.model.PartnerUserInfoModel;
import com.psm.boot.common.model.LogModel;
import com.psm.boot.common.service.LogService;
import com.psm.boot.mdm.controller.VendorCriteria;
import com.psm.boot.mdm.model.VendorModel;
import com.psm.boot.mdm.service.VendorService;

@Service
@Transactional
public class PartnerLoginUserService {
    @Autowired
    private PartnerLoginUserMapper loginUserMapper;
    @Autowired
    private LogService logService;
    @Autowired
    private VendorService vendorService;
    
    public PartnerLoginUserModel getUserByPortalId(String portalId) throws Exception {
        return this.loginUserMapper.getUserByPortalId(portalId);
    }
    
    public PartnerLoginUserModel getUserByVendorCd(String vendorCd) throws Exception {
        return this.loginUserMapper.getUserByVendorCd(vendorCd);
    }

    public PartnerUserInfoModel getUserByToken(String token) throws Exception {
        String vendorCd = token;
        VendorModel vendor = vendorService.getVendorInfo(new VendorCriteria(), vendorCd);
        PartnerUserInfoModel userInfoModel = null;
        if (vendor != null && vendor.getVendorCd() != null && !vendor.getVendorCd().equals("")) {
        	userInfoModel = new PartnerUserInfoModel();
        	// 사용자 정보 셋팅
        	userInfoModel.setVendor(vendor);

            LogModel log = new LogModel("partnerlogin", vendor.getVendorCd(), null, null, vendor.getVendorCd() + ':' + vendor.getVendorName() + " Login", null, null);
            logService.createLog(log);
        } else {
        	LogModel log = new LogModel("partnerloginFailed", vendorCd, null, null, vendorCd + ':' + " Login has been Failed", null, null);
            logService.createLog(log);
        }
        return userInfoModel;
    }
    
    
}
