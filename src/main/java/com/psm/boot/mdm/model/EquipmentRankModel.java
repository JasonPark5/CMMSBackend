package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentRankModel extends BaseModel {
	// 사업장코드
	private String plantCd;

	// 설비코드
	private String equipmentCd;

	// 이력번호
	private int recordNo;
	
	private String changeReason;

	// 등급
	private String grade;
	private String gradeName;

	// 평가점수
	private int estimationScore;

	// 등급변경일자
	private String gradeDate;
}
