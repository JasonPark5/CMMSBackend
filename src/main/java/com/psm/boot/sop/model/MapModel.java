package com.psm.boot.sop.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class MapModel extends BaseModel {
	// 지도 일련번호
	private String sopMapId;

	// 사업장 코드
	private String plantCd;
	
	// 사업장명
	private String plantName;

	// 지도명
	private String mapName;
	
	// 지도 넓이에 따른 높이 비율
	private float ratio;

	// 사용여부
	private String useFlag;

	// 첨부파일코드 SEQ
	private String sysAttachFileId;

	// Content-Type
    private String contentType;
    
    private List<MapProcessModel> mapProcesses;
    private List<MapProcessModel> deleteMapProcesses;

	private int sortOrder;
}
