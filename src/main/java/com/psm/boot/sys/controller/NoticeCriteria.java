package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class NoticeCriteria extends ParamModel {
	private String sysNoticeId;
	private int pagelimit = 0;
	private String vendorFlag;
}