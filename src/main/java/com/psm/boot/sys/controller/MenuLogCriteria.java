package com.psm.boot.sys.controller;

import lombok.Data;

@Data
public class MenuLogCriteria {
    private String deviceType;
    private String userId;
	private String[] period;
}