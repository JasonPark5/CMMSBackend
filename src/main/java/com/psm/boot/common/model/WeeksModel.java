package com.psm.boot.common.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WeeksModel extends BaseModel {

	// 년도
	private String year;

	// 월
	private String month;

	// 주차
	private String weeks;
}
