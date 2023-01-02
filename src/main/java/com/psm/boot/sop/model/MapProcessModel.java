package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class MapProcessModel extends BaseModel {
	// 지도별 공정 일련번호
	private String sopMapProcessId;

	// 지도 일련번호
	private String sopMapId;

	// 공정코드
	private String processCd;

	// 공정명
	private String processName;

	// 지도명
	private String mapName;

	// X좌표
	private int x;

	// Y좌표
	private int y;

	// 넓이
	private int w;

	// 높이
	private int h;
}
