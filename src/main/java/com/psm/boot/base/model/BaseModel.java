package com.psm.boot.base.model;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.psm.boot.base.security.util.StringUtil;
import lombok.Data;

@Data
public class BaseModel {
	// 다국어용 언어구분
	private String lang;
	// CU flag
	private String editFlag;

	// 등록자
	private String regUserId;
	// 등록자명
	private String regUserName;

	// 수정자
	private String chgUserId;
	// 수정자명
	private String chgUserName;
    
    private String userDeptCd;

    // 결재관련
    private String approvalTypeCd;
    private String approvalStatusCd;
    private String approvalStatusName;
    private String sysApprovalRequestId;
    
	private String[] plantCdList;

	// 최초등록일
    private String regDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    private String regDtStr;
    private String regDtStrTime;
    
	// 최종변경일
    private String chgDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    private String chgDtStr;
    private String chgDtStrTime;


	public String getLang() {
		return (StringUtil.isEmpty(lang) ? "kr" : lang);
	}

	public void setLang(String lang) {
		this.lang = lang;
	}

}
