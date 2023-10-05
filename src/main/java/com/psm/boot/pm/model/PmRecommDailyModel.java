package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class PmRecommDailyModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 작업요청 일련번호
	private String woRequestId;

	// 작업명
	private String woRequestName;

	// 발행 부서
	private String deptCd;
	private String deptName;

	// 작업 유형
	private String woWorkTypeCd;
	private String woWorkTypeName;

	// 대상 설비
	private String equipmentCd;
	private String equipmentName;
	private String equipmentNo;

	// 기능위치
	private String funcLocationCd;
	private String funcLocationName;

	private String costCenterCd;
	private String costCenterName;

	// 작업요청 세부사항
	private String remark;

	private String userId;

	private String userName;

	private String woRequestDt;

	private String woWorkReqStepCd;
	private String woWorkReqStepName;

	private String deptNames;

	private String dailyCheckId;
	private String dailyCheckResultId;

	private String refusalReason;
	private String companionFlag;


	// 점검부서
	private String checkDeptCd;
	private String checkDeptName;
	// 점검명
	private String dailyName;

	// 점검월
	private String checkDate;



}
