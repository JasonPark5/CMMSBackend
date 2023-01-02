package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 첨부파일설정 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class ExcelUploadSettingModel extends BaseModel {
	// 업무구분코드
	private String taskClassCd;

	// 업무구분설명
	private String taskClassDesc;

	// 사용여부
	private String useFlag;
}