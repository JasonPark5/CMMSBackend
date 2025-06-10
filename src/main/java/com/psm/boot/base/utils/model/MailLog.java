package com.psm.boot.base.utils.model;

import lombok.Data;

import java.util.Date;

@Data
public class MailLog {
	// 로그번호 SEQ
	private String sysLogMailId;

	// 발송자아이디
	private String senderId;

	// 발송자이메일
	private String senderEmail;

	// 수신자아이디
	private String receiverId;

	// 수신자이메일
	private String receiverEmail;

	// 제목
	private String title;

	// 내용
	private String contents;
    private String contentHtml;

	// 발송일시
	private Date sendDt;

	// 발송여부
	private String sendYn;

	// 실패사유
	private String failDesc;
}
