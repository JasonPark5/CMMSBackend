package com.psm.boot.main.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class MainCriteria extends ParamModel {
	// 사업장코드
	private String plantCd;
	// 공정코드
	private String processCd;
	// 부서코드
	private String deptCd;
	// 날짜
	private String date;
	// 지도 일련번호
	private String sopMapId;
	// 작업위치 번호
	private String sopMapResultId;
	// 작업위치 X좌표
	private int locationXcoordinate;
	// 작업위치 Y좌표
	private int locationYcoordinate;
	// 작업허가서
	private String[] workPermitPeriod;
	// 위험성평가
	private String[] assessRiskPeriod;
	// MOC
	private String[] mocPeriod;
	// 사고
	private String[] accidentPeriod;
	// 설비점검
	private String[] equipCheckPeriod;
	// 조치완료 요청일
	private String[] actionCompleteRequestDates;
	// 조치부서_조치부서는 변경가능
	private String actionDeptCd;
	private String ibmTaskTypeCd;
}