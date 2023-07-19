package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class LoginLogCriteria extends ParamModel {
	private String adminFlag;
	private String deviceType;
	// 사용여부
	private String loginType;

	private String sysLoginLogId;

	private String startYmd;
	private String endYmd;
}