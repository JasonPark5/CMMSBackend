package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentBomModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 설비별 BOM 일련번호
	private String equipmentBomCd;
	// BOM 명
	private String equipmentBomName;
	// 상위 BOM 코드
	private String upEquipmentBomCd;

	// 설비번호
	private String equipmentCd;
	private String equipmentNo;
	private String equipmentName;

	// BOM 구분
	private String equipmentBomTypeCd;
	private String equipmentBomTypeName;


	// BOM 연결코드(설비/자재)
	private String equipmentBomConnCd;
	
	private String materialUnitCd;
	private String materialUnitName;
	private String materialNo;

	private float realStock;

	// 사용여부
	private String useFlag;

	// 항목번호
	private int sortOrder;
	
	private int unit;
	
	private int price;
}
