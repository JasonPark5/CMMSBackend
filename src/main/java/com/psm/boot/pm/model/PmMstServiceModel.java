package com.psm.boot.pm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class PmMstServiceModel extends BaseModel {
	// 작업지시번호
	private String pmMstId;

	// 작업계획일련번호
	private String pmMstWorkId;

	// 용역업체 일련번호
	private String vendorCd;
	private String vendorName;

	// 작업내용
	private String workContents;

	// 작업일
	private String workDt;

	// 수량
	private int manCnt;

	// 단가
	private int priceCost;

	// 원가요소
	private String costFactorCd;

	// 인건비
	private int manCost;

	// 자재비
	private int materialCost;

	// 합계
	private int sumCost;

}
