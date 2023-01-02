package com.psm.boot.base.security.model.token;

import java.io.Serializable;

import lombok.Data;

@Data
public class TokenResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private String message;
    private String subject;
    private String userid;
    private String dispname;
    private String scopes;
    private String clientip;
    private String expiredtime;

    protected TokenResponse() {

    }

    public TokenResponse(String message,
            String subject,
            String userid,
            String dispname,
            String scopes,
            String clientip,
            String expiredtime) {
        super();
        this.message = message;
        this.subject = subject;
        this.userid = userid;
        this.dispname = dispname;
        this.scopes = scopes;
        this.clientip = clientip;
        this.expiredtime = expiredtime;
    }
}
