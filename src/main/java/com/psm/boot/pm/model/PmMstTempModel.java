package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class PmMstTempModel extends BaseModel {
	// PM 작업 일련번호
	private String pmMstWorkId;

	// PM 마스터 일련번호
	private String pmMstId;

	// PM 마스터 명
	private String pmMstWorkName;

	// 사용여부
	private String useFlag;

	private List<PmMstWorkModel> activityList;
}
