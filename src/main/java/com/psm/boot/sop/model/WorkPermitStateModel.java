package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkPermitStateModel extends BaseModel {
	// 구분
	private String workYear;
	// 화기
	private int fire;
	// 일반
	private int normal;
	// 소계
	private int subSum;
	// 밀폐
	private int confinedSpace;
	// 정전
	private int blackout;
	// 방사선
	private int radiation;
	// 굴착
	private int excavation;
	// 고소
	private int highPlace;
	// 중장비
	private int heavyEquipment;
	// 총계
	private int totalSum;
}
