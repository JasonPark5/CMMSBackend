package com.psm.boot.sop.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkMapResultModel extends BaseModel {
	// 작업위치 번호
	private String sopMapResultId;
	
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 지도 일련번호
	private String sopMapId;

	// 작업위치 X좌표
	private int locationXcoordinate;

	// 작업위치 Y좌표
	private int locationYcoordinate;
	
	// 작업위치 Y좌표
	private float ratio;
	
	// 작업위치 별 허가서, 보충작업 목록
	private List<WorkMapResultTypeModel> resultTypes;
}
