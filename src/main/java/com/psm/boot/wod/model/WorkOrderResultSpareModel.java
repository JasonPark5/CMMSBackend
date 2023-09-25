package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkOrderResultSpareModel extends BaseModel {
	// 작업지시번호
	private String workResultId;

	// 작업계획일련번호
	private String workResultWorkId;

	// 예비품 일련번호
	private String workResultSpareId;

	// 예비품
	private String spareName;

	// 예비품 개수
	private String spareCnt;
}
