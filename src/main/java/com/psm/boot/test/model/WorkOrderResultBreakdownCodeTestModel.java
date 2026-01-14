package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkOrderResultBreakdownCodeTestModel extends BaseModel {
	// 고장일련번호
	private String workResultBreakdownId;

	// 고장결과 구분
	private String breakdownResultTypeCd;

	// 결과코드
	private String resultTypeCd;
}
