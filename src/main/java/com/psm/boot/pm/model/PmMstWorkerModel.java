package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class PmMstWorkerModel extends BaseModel {
	// 작업계획 일련번호
	private String pmMstId;

	// 작업계획 일련번호
	private String pmMstWorkId;

	// 작업자 일련번호
	private String pmMstWorkerId;

	// 작업자
	private String workerName;

	// 작업자 일련번호
	private String skillName;

}
