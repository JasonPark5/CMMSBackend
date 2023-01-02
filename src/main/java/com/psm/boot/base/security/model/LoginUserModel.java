package com.psm.boot.base.security.model;

import lombok.Data;

@Data
public class LoginUserModel {
	private String userId;
	private String loginId;
	private String loginPwd;
	private String userName;
}
