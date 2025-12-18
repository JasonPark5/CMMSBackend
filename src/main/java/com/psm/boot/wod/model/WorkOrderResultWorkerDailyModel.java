package com.psm.boot.wod.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkOrderResultWorkerDailyModel extends BaseModel {
	// 작업자별 할당일 일련번호
	private String workResultDailyId;

	// 작업자 일련번호
	private String workResultWorkerId;

	// 할당일
	private String workDate;

	// 할당시간
	private String workTime;

	// 작업계획 일련번호
	private String workResultWorkId;

	private String workPlanId;
}
