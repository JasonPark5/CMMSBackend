package com.psm.boot.base.security.model;

import lombok.Data;

@Data
public class PartnerLoginUserModel {
	private String vendorCd;
	private String portalId;
	private String portalPw;
	private String vendorName;
	private String portalConnFlag;
}
