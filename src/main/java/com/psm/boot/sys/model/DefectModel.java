package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 공지사항 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class DefectModel extends BaseModel {
	// 결함번호
	private String sysDefectId;

	// 메뉴 SEQ
	private String sysMenuId;
	private String menuNm;

	// 결함유형
	private String sysDefectCd;
	private String sysDefectName;

	// 제목
	private String defectTitle;

	// 내용
	private String defectContents;

	// 결함상태
	private String defectStatusCd;
	private String defectStatusName;

	// 답변
	private String defectAnswer;
}