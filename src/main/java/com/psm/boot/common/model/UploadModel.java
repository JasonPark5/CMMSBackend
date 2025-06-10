package com.psm.boot.common.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
public class UploadModel extends BaseModel {

	// 첨부파일코드 SEQ
	private String sysAttachFileId;

	// 업무구분코드
	private String taskClassCd;

	// 업무 SEQ
	private String taskKey;
	
	// 업무 SEQ - 테이블의 경우 처음 가지게 되는 임시 키값
	private String tempTaskKey;

	// 원본파일명
	private String oriFileNm;

	// 저장파일명
	private String saveFileNm;

	// 파일확장자
	private String fileExt;

	// 파일크기
	private Long fileSize;

	// 물리파일경로
	private String filePhysicalPath;

	// 파일다운로드 경로
	private String fileDownPath;

	// Content-Type
    private String contentType;

	// 첨부파일 설명
	private String description;
	
	// 이미지 미리보기
	private String previewImage;
	private String bigPreviewImage;

    private String delDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

    public UploadModel() {
    }
    
    public UploadModel(String taskClassCd, String taskKey) {
    	this.taskClassCd = taskClassCd;
    	this.taskKey = taskKey;
    }
    
    public UploadModel(String taskClassCd, String taskKey, String tempTaskKey) {
    	this.taskClassCd = taskClassCd;
    	this.taskKey = taskKey;
    	this.tempTaskKey = tempTaskKey;
    }

    public UploadModel(String taskClassCd, String taskKey, 
    		String oriFileNm, String saveFileNm, String fileExt, 
    		Long fileSize, String filePhysicalPath, String fileDownPath, 
    		String contentType, String description) {
    	this.taskClassCd = taskClassCd;
    	this.taskKey = taskKey;
        this.oriFileNm = oriFileNm;
        this.saveFileNm = saveFileNm;
        this.fileExt = fileExt;
        this.fileSize = fileSize;
        this.filePhysicalPath = filePhysicalPath;
        this.fileDownPath = fileDownPath;
        this.contentType = contentType;
        this.description = description;
    }
}
