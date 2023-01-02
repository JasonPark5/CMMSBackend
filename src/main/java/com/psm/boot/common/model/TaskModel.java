package com.psm.boot.common.model;

import lombok.Data;

@Data
public class TaskModel {
	// 제목
	private String title;

	// 부제목
	private String subTitle;
	
	// 갯수
	private int cnt;
}
