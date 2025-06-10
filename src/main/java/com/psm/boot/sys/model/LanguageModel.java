package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class LanguageModel  extends BaseModel {
	// 다국어 일련번호
	private String sysLanguageId;

	// 다국어 처리 키(한국어)
	private String languageKey;

	// 다국어-한국어
	private String languageKr;

	// 다국어-영문
	private String languageEn;

	// 다국어-일본어
	private String languageJa;

	// 다국어-중국어간체
	private String languageZhCn;

	// 다국어-중국어번체
	private String languageZhTw;

	// 사용여부
	private String useFlag;

}