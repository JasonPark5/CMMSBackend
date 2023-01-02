package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

import java.util.List;

@Data
public class ProcessModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 공정코드
	private String processNo;
	private String processCd;
	private String code;
	private String codeName;

	// 공정명
	private String processName;

	// 레벨이 20일때만
	private String upProcessCd;
	private String upProcessName;

	// 코드(공정:10, 단위공정 : 20)
	private String processLevelCd;

	// 공정설명
	private String processDesc;

	// 복수
	private String managementDepts;

	// 정렬순서
	private int orderNo;

	private String psmFlag;
	// 사용여부
	private String useFlag;
	// 주재료
	private String mainMaterial;
	// 근로자수	
	private String workerCnt;
	// 생산품
	private String productName;

	// 작업발생주기코드
	private String workCycleCd;
	// 작업시간(1회)
	private String workingTime;

	private String temperature;

	// 공정별 부서
	private List<ProcessDeptModel> deptList;
}
