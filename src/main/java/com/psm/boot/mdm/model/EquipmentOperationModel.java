package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class EquipmentOperationModel extends BaseModel {
	// 가동일련번호
	private String equipmentOperationId;

	// 설비코드
	private String equipmentCd;

	// 가동정지명(정지사유)
	private String breakName;

	// 가동정지 시작일
	private String breakStartDt;

	// 가동정지 종료일
	private String breakEndDt;

	// 발생번호
	private String breakNo;

	// 고장 시작시간
	private String breakStartTime;

	// 고장 종료시간
	private String breakEndTime;

	// 가동정지시간
	private Double breakTime;

	// 비고
	private String remark;

	private String breakTypeCd;

}
