package com.psm.boot.kpi.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class KpiTargetModel extends BaseModel {
	// 안전보건목표 일련번호
	private String kpiTargetId;

	// 사업장
	private String plantCd;
	private String plantName;

	// 추진부서
	private String propelDeptName;

	// 대상년도
	private String targetYear;

	// 작성부서
	private String writeDeptCd;
	private String writeDeptName;

	// 작성일
	private String writeDt;
	
	// 계획
	private List<KpiTargetPlanModel> plans;
	private List<KpiTargetPlanModel> deletePlans;

}
