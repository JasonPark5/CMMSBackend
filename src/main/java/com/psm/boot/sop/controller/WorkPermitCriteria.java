package com.psm.boot.sop.controller;

import java.util.List;

import com.psm.boot.base.model.ParamModel;
import com.psm.boot.sop.model.GasModel;
import com.psm.boot.sop.model.GasPrintModel;
import com.psm.boot.sys.model.CodeMstModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class WorkPermitCriteria extends ParamModel {	
	// 작업허가서 일련번호
	private String sopWorkPermitId;
	
	// 사업장 코드
	private String plantCd;

	// 허가기간
	private String[] permitDates;

	// 신청인 부서코드
	private String applicationDeptCd;

	// 발급자 부서코드
	private String issuedDeptCd;

	// 허가서 구분_화기/일반
	private String permitTypeCd;

	// 보충작업구분
	private String supplementWorkTypeCd;

	// 진행단계 코드
	private String swpStepCd;

	// 일반/화기 + 보충작업
	private String sopWorkTypeCd;
	
	// 작업위치 번호
	private String sopMapResultId;
	
	// 년도 기간
	private String[] years;
	
	// 공정
	private String processCd;
	
	// 년도
	private String year;
	
	// 업체
	private String vendorCd;
	
	// 담당자
	private String workManagerId;

	// 작업허가요청
	private String swpWorkRequestCd;
	
	// 가스 id 목록
	private List<GasModel> gases;

	private List<GasPrintModel> gasPrints;
	
	private List<CodeMstModel> suppleTypes;
	
	// 작업계획 일련번호
	private String workPlanId;

	private String regUserId;
}