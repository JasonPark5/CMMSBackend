package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 공지사항 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class NoticeModel extends BaseModel {
	// 공지사항 번호
	private String sysNoticeId;

	// 공지분류
	private String noticeClassCd;
	private String noticeClassName;

	// 제목
	private String noticeTitle;

	// 내용
	private String noticeContents;

	// 팝업여부
	private String popupFlag;

	// 팝업시작일자
	private String popupStartDate;

	// 팝업종료일자
	private String popupEndDate;

	// 업체 공지사항 유무
	private String vendorFlag;
	
	private boolean expanded;
	private boolean dayView;

}