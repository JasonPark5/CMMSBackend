package com.psm.boot.wod.model;

import java.util.ArrayList;
import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkRequestModel extends BaseModel {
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
	
	private String emergencyFlag;
	private String emergencyFlagName;
	private String emergencyReason;
	private String mocId;
	private String mocName;

	private String dailyCheckId;
	private String minEquipmentCheckId;

	private String refusalReason;
	private String companionFlag;

	private String breakdownFlag;
	private String breakRemark;
	private String phenomenons;
	private String causes;
	private String actions;

	private List<WorkRequestDeptModel> deptList;
	// 설비 목록
	private List<WorkRequestEquipModel> equipList = new ArrayList<>();
	private List<WorkRequestEquipModel> deleteEquipList = new ArrayList<>();
	// 정비오더 발행부서
	private String workDeptCd;
	private String workDeptName;
}
