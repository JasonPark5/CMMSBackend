package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class StepperMstModel extends BaseModel {
	// STEPPER 그룹코드
	private String stepperGrpCd;

	// STEPPER 마스터코드
	private String stepperMstCd;

	// STEPPER 마스터명
	private String stepperMstNm;
	private String stepperMstNmKr;
	private String stepperMstNmEn;
	private String stepperMstNmJa;
	private String stepperMstNmZhCn;
	private String stepperMstNmZhTw;

	// 설명
	private String remark;

	// 아이콘Class
	private String iconClass;

	// 색상Class
	private String colorClass;

	// 뷰파일경로
	private String vuePath;

	// 순서
	private int sortOrder;

	// 사용여부
	private String useFlag;
}
