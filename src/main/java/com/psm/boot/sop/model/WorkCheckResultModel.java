package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class WorkCheckResultModel extends BaseModel {
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 보충작업구분
	private String supplementWorkTypeCd;

	// 점검항목 일련번호
	private String sopCheckItemId;

	// 체크항목 종류
	private String sopCheckItemKindCd;

	// 점검항목명
	private String checkItemName;

	// 필요
	private String necessaryFlag;

	// 확인
	private String confirmFlag;

	// 확인자
	private String confirmUserId;
	
	// 확인자명
	private String confirmUserName;

}
