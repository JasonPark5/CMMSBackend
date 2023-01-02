package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class KoraDocumentModel extends BaseModel {
	// 사업장코드
	private String plantCd;
    private String plantName;
	

    private String regName;
    
    // 화학사고예방관리계획서 일련번호
    private String koraDocumentId;

    // 화학사고예방관리계획서 제출 구분코드
    private String koraSubmitTypeCd;
    private String koraSubmitTypeName;

    // 화학사고예방관리계획서 작성수준 코드
    private String koraSubmitLevelCd;
    private String koraSubmitLevelName;

    // 화학사고예방관리계획서 제출 일자
    private String documentDate;

    // 화학사고예방관리계획서 제목
    private String documentTitle;

    // 화학사고예방관리계획서 내용
    private String documentContents;
}
