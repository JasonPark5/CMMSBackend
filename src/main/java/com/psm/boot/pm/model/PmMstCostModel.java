package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class PmMstCostModel extends BaseModel {
	// PM마스터 일련번호
	private String pmMstId;

	// 코스트센터 코드
	private String costCenterCd;
	private String costCenterNo;
	private String costCenterName;

	// 정산율
	private int calculatePercent;

	// 정산금액
	private int calculateCost;

	// 비고
	private String remark;
}
