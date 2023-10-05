package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class PmRecommCheckModel extends BaseModel {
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

	private String minEquipmentCheckId;
	private String minEquipmentTypeCheckItemId;

	private String refusalReason;
	private String companionFlag;

	private String equipmentCdName;
	 // 점검부서
	 private String checkDeptCd;
	 private String checkDeptName;
	// 점검 예정자 ID
	 private String checkScheduleUserId;
	 private String checkScheduleUserName;

	// 점검자 ID
	 private String checkUserId;
	 private String checkUserName;

	 // 점검일
	private String checkDate;

	private String statusCd;

	// 계획수립/점검중/점검완료
	 private String checkStatusCd;
	 private String checkStatusName;

	 private String checkResultCd;
	 private String checkResultName;
}
