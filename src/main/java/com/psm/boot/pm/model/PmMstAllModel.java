package com.psm.boot.pm.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class PmMstAllModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// PM 마스터 일련번호
	private String pmMstId;

	// PM 마스터 명
	private String pmMstName;

	// 기능위치
	private String funcLocationCd;

	// 선행 작업계획 일련번호
	private String preWorkPlanId;

	// 요청인
	private String reqUserId;
	private String reqUserName;

	// 작업계획자
	private String planUserId;
	private String planUserName;

	// 요청부서
	private String reqDeptCd;
	private String reqDeptName;

	private String costCenterCd;
	private String costCenterNo;
	private String costCenterName;

	// 작업부서
	private String workDeptCd;
	private String workDeptName;

	// PM 유형코드
	private String pmTypeCd;
	private String pmTypeName;

	// PM예상시간
	private String pmTime;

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

	// PM 최근실시일
	private String pmLastDt;

	// PM 다음예정일
	private String pmNextDt;

	// 작업요청 사항
	private String remark;

	// 계획기간일수
	private String planPeriod;

	// 사용여부
	private String useFlag;
	private String useFlagName;

	private List<PmMstEquipModel> equipList;
	private List<PmMstEquipModel> deleteEquipList;
}
