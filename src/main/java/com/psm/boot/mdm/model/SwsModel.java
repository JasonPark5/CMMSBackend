package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class SwsModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSwsId;

	// 사업장코드
	private String plantCd;
	private String plantName;

	// 안전작업 표준 관리번호
	private String swsNo;

	// 안전작업표준 명
	private String swsName;

	// 목적
	private String purpose;

	// 작업중요도
	private String workImportantCd;
	private String workImportantName;

	// 작업예상시간
	private String termTm;

	// 안전작업허가서 발행필요 여부
	private String swpFlag;

	// 사용여부
	private String useFlag;

	// 일련번호 키
	private String groupId;

	// 시스템 리비전번호
	private int sysRevision = 1;

	// 리비전번호
	private String revisionNum;

	// 개정 변경내용
	private String revisionContent;
	
	private String revisionFlag;
}
