package com.psm.boot.sys.model;

import lombok.Data;

@Data
public class MenuManualModel {
	// 메뉴 SEQ
	private String sysMenuId;
	private String menuNm;

	// 매뉴얼 내용
	private String content;

	// 사용여부
	private String useFlag;

	//PDF 사용여부
	private String pdfUseFlag;
	
	private String existManual;

	private String pdfDownPath;
}
