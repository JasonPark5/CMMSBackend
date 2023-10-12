package com.psm.boot.kpi.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class KpiTargetResultModel extends BaseModel {
	// 안전보건목표 실적 일련번호
	private String kpiTargetResultId;
	
	// 안전보건목표 계획 일련번호
	private String kpiTargetPlanId;

	// 안전보건목표 일련번호
	private String kpiTargetId;

	// 실적월
	private String month;

	// 실적내용
	private String resultContents;

	private String resultValue;

	// 담당자id
	private String managerUserId;
	private String managerUserName;
}
