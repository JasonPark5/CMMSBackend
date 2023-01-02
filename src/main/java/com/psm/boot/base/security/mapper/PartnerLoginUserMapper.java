package com.psm.boot.base.security.mapper;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.base.security.model.PartnerLoginUserModel;

@DefaultConnMapper
public interface PartnerLoginUserMapper {
    public PartnerLoginUserModel getUserByPortalId(@Param("portalId") String portalId) throws Exception;
    public PartnerLoginUserModel getUserByVendorCd(@Param("vendorCd") String vendorCd) throws Exception;
    
}
