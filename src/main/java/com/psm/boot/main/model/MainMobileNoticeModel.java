package com.psm.boot.main.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class MainMobileNoticeModel extends BaseModel {
	private String sysNoticeId;
	private String noticeClassCd;
	private String noticeClassName;
	private String noticeTitle;
	private String regDtStr;
}
