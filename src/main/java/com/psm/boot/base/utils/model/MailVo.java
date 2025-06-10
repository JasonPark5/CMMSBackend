package com.psm.boot.base.utils.model;

import lombok.Data;

@Data
public class MailVo {
    private String title;
    private String contents;
    private String receiver;
    private String[] recipientsEmailAddress;
    private String[] recipientsId;
    private String sender;
    private String senderEmail;
    private String desc;
}
