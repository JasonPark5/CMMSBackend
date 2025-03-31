package com.psm.boot.wod.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkOrderResultModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 작업결과 일련번호
	private String workResultId;

	// 작업계획 일련번호
	private String preWorkPlanId;
	private String workPlanId;

	// 작업지시번호
	private String workOrderNo;

	// 작업명
	private String workResultName;
	private String workPlanName;

	// 작업부서
	private String workDeptCd;
	private String workDeptName;

	// 작업요청 일련번호
	private String woRequestId;

	// 요청부서
	private String reqDeptCd;
	private String reqDeptName;

	// 요청인
	private String reqUserId;
	private String reqUserName;

	// 요청서 발행일
	private String reqDt;

	// 작업 유형코드
	private String woWorkTypeCd;
	private String woWorkTypeName;

	// 대상 설비
	private String equipmentCd;
	private String equipmentNo;
	private String equipmentName;

	// 기능위치
	private String funcLocationCd;
	private String funcLocationName;

	// 작업요청 세부사항
	private String remark;

	// 안전작업허가서 발행여부
	private String swpFlag;

	// 작업진행 상태
	private String woWorkPlanStepCd;
	private String woWorkPlanStepName;

	private String preWoWorkPlanStepCd;

	private String planDtm;
	
	private String[] planDts;
	private String planDtsStr;

	// 목표 시작일
	private String planStartDt;

	// 목표 시작시간
	private String planStartTime;

	// 목표 완료일
	private String planEndDt;

	// 목표 종료시간
	private String planEndTime;


	private String resultDtm;
	
	private String[] resultDts;
	private String resultDtsStr;
	
	// 실제 시작일
	private String resultStartDt;

	// 실제 완료일
	private String resultEndDt;

	// 작업지시자
	private String planUserId;
	private String planUserName;

	private String workDepts;

	private List<WorkOrderResultCostModel> costList;
	private List<WorkOrderResultEquipModel> equipList;
}
