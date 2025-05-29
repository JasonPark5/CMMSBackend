package com.psm.boot.base.model;


import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.base.utils.AES256Util;

public class ParamModel {
	// 다국어용 언어구분
	private String lang;

	private String defaultVendorCd;

	private String[] plantCdList;

	public String getLang() {
		return (StringUtil.isEmpty(lang) ? "kr" : lang);
	}

	public void setLang(String lang) {
		this.lang = lang;
	}

	public String getDefaultVendorCd() {
		return defaultVendorCd;
	}

	public void setDefaultVendorCd(String defaultVendorCd) {
		AES256Util aes256Util = new AES256Util();
		try {
			this.defaultVendorCd = aes256Util.fullDecode(defaultVendorCd);
		} catch (Exception e) {
			this.defaultVendorCd = defaultVendorCd;
		}
	}

	public String[] getPlantCdList() {
		return plantCdList;
	}

	public void setPlantCdList(String[] plantCdList) {
		this.plantCdList = plantCdList;
	}

}
