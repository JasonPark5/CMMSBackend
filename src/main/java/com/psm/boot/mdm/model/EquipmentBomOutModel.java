package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.sp.model.MaterialOutModel;
import lombok.Data;

import java.util.List;

@Data
public class EquipmentBomOutModel extends BaseModel {
	// 사업장코드
	private String plantCd;

	// 설비자재 출고이력 일련번호
	private String equipmentOutCd;

	// 설비자재 일련번호
	private String equipmentBomCd;

	// 출고일
	private String outDt;

	// WO 코드
	private String workOrderCd;

	// 작업명
	private String workOrderName;

	// 출고수량
	private Long outStock;

}
