package com.psm.boot.kpi.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class KpiTargetPlanModel extends BaseModel {
	// 안전보건목표 계획 일련번호
	private String kpiTargetPlanId;

	// 안전보건목표 일련번호
	private String kpiTargetId;

	// 안전보건목표 세부추진사항 일련번호
	private String kpiMstDetailId;
	
	// 안전보건목표 결과 일련번호
	private String kpiTargetResultId;

	// 안전보건목표 일련번호
	private String kpiMstId;

	// 구분
	private String kpiTypeName;

	// 해당부서
	private String deptCd;
	private String deptName;

	// kpi 성과지표
	private String kpi;


	// 성과목표
	private String performanceGoal;
	// 성과목표 단위
	private String performanceUnit;

	// 현황
	private String status;

	// 달성율
	private String achievementRate;

	// 예산
	private String budget;

	// 실적내용
	private String performanceDetails;

	private String kpiCalculation;

	// 비고
	private String remark;

	// 1월 계획
	private String month1;

	// 2월 계획
	private String month2;

	// 3월 계획
	private String month3;

	// 4월 계획
	private String month4;

	// 5월 계획
	private String month5;

	// 6월 계획
	private String month6;

	// 7월 계획
	private String month7;

	// 8월 계획
	private String month8;

	// 9월 계획
	private String month9;

	// 10월 계획
	private String month10;

	// 11월 계획
	private String month11;

	// 12월 계획
	private String month12;
	
	// 결과
	private List<KpiTargetResultModel> results;
	private List<KpiTargetResultModel> deleteResults;

}
