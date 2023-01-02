package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkCheckResultPrintModel extends BaseModel {
	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 점검항목명
	private String checkItemName;

	// 필요
	private String necessaryFlag;

	// 확인
	private String confirmFlag;
	
	// 확인
	private String value;
	
	// type
	private String type1;
	private String type2;
	private String type3;
}
