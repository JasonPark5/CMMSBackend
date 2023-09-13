package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.wod.model.WorkOrderResultBreakdownCodeModel;
import lombok.Data;

import java.util.List;

@Data
public class EquipmentBreakdownCodeModel extends BaseModel {
	// 고장일련번호
	private String equipmentBreakdownId;

	// 고장결과 구분
	private String breakdownResultTypeCd;

	// 결과코드
	private String resultTypeCd;
}
