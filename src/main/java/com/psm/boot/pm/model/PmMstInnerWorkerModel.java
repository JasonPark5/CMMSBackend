package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class PmMstInnerWorkerModel extends BaseModel {
	// pm마스터 아이디
	private String pmMstId;

	// pm마스터 작업 아이디
	private String pmMstWorkId;

	// 내부작업자 아이디
	private String userId;
}
