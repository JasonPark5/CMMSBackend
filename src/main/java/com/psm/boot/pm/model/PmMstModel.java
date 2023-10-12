package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;

import com.psm.boot.mdm.model.SwsCostModel;
import com.psm.boot.mdm.model.SwsEquipmentModel;
import com.psm.boot.mdm.model.SwsWorkModel;
import lombok.Data;

import java.util.List;

@Data
public class PmMstModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// PM 마스터 일련번호
	private String pmMstId;

	// PM 마스터 명
	private String pmMstName;

	// 요청부서
	private String reqDeptCd;
	private String reqDeptName;

	// 작업부서
	private String workDeptCd;
	private String workDeptName;

	// PM 유형코드
	private String pmTypeCd;
	private String pmTypeName;

	// PM주기
	private int pmCycleTerm;

	// PM주기 단위
	private String pmCycleUnitCd;
	private String pmCycleUnitName;

	// 대상설비
	private String equipmentCd;
	private String equipmentName;

	// PM최초 시작일
	private String pmFirstDt;

	// PM 다음예정일
	private String pmNextDt;

	// 작업요청 사항
	private String remark;

	// 기능위치
	private String funcLocationCd;
	private String funcLocationName;

	// 코스트센터
	private String costCenterCd;

	// 선행 작업계획 일련번호
	private String preWorkPlanId;

	// 작업계획자
	private String planUserId;
	private String planUserName;

	// 계획기간일수
	private int planPeriod;

	// 오더발생기준일
	private int pmBaseDate;

	// 안전작업허가 발생여부
	private String permitFlag;

	private String pmOrderDate;

	private String produceFlag;
	private String produceFlagName;
	private String pmRecentDt;

	private String workPlanName;
	private String start;
	private String end;
	private String woWorkTypeName;
	private String woWorkPlanStepCd;
	private String woWorkPlanStepName;
	private String woRequestId;
	private String workPlanId;
	private String title;

	private String workDepts;
	private String operationTime;
	private String operationSumTime;

	private List<PmMstEquipModel> equipList;

	private List<PmMstCostModel> costList;

	private List<PmMstWorkModel> workList;

}
