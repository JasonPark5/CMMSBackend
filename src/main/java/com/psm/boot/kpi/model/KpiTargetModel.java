package com.psm.boot.kpi.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class KpiTargetModel extends BaseModel {
	private String plantCd;
	private String plantName;

	// kpi 지표 일련번호
	private String kpiTargetId;

	// 목표년도
	private String targetYear;

	// KPI 목표 분류
	private String kpiTypeCd;

	// KPI 구분
	private String kpiDivision;

	// 측정지표
	private String kpi;

	// 산정식
	private String kpiCalculation;

	// kpi 목표
	private String kpiTarget;

	private String kpiThanCd;

	// 정렬순서
	private int sortOrder;

	private String mon1;
	private String mon2;
	private String mon3;
	private String mon4;
	private String mon5;
	private String mon6;
	private String mon7;
	private String mon8;
	private String mon9;
	private String mon10;
	private String mon11;
	private String mon12;

}
