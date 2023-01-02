package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 첨부파일설정 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class AttachSettingModel extends BaseModel {
	
	// 업무구분코드
	private String taskClassCd;

	// 업무구분설명
	private String taskClassDesc;

	// 허용확장자
	private String acceptExt;

	// 업로드가능파일수
	private int limitCnt;

	// 업로드가능파일크기
	private int limitSize;

	// DragDrop허용여부
	private String dragDropFlag;

	// 파일다중선택가능여부
	private String multipleSelFlag;

	// 미리보기여부
	private String previewFlag;

	// 설명작성 가능여부
	private String explainFlag;

	// 이미지전용 여부
	private String onlyImageFlag;

	// 이미지 넓이
	private int imgWidth;

	// 이미지 높이
	private int imgHeight;

	// 사용여부
	private String useFlag;

	private int resizeWidth;

	private float resizeQuality;

}