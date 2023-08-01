package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class HolidayModel extends BaseModel {
	// 휴무일 일련번호
	private String sysHolidayId;

	// 휴무일 명
	private String holidayName;

	// 휴무일
	private String holidayDt;

	// 휴무일 구분
	private String holidayFlag;
}