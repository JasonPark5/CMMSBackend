package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 배치관리
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class BatchSettingModel extends BaseModel {
	// 배치아이디
	private String batchId;

	// 배치 클래스명
	private String batchClassName;

	// 배치명
	private String batchName;

	// 크론 표현식
	private String cronOption;

	// 설명
	private String remark;

	// 반복주기 형태
	private String batchCycleRpt;

	// 매월매주구분
	private String batchCycleRptType1;

	// 고정일자
	private String batchCycleRptType2;

	// 고정요일
	private String batchCycleRptType3;

	// 반복text
	private String batchCycleRptType4;

	// 실행주기 시간/분 구분
	private String batchCycleRptType5;

	// 실행주기 구분
	private String batchCycleExe;

	// 실행주기 시간
	private String batchCycleHour;

	// 실행주기 분
	private String batchCycleMin;

	// 사용여부
	private String useFlag;
}