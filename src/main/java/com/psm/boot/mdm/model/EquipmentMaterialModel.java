package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentMaterialModel extends BaseModel {
	// 설비자재코드
	private String equipmentMaterialCd;
	// 설비코드
	private String equipmentCd;

	// 공정코드
	private String processCd;

	// 자재코드
	private String materialCd;
	private String materialName;

	// 화학자재 여부 화학자재마스터에 등록된 자재이면 'Y'
	private String chemMaterialFlag;

	// 화학자재 일 취급량
	private String chemDailyVolume;

	// 화확자재 일 취급시간
	private String chemDailyHour;
}
