package com.psm.boot.base.security.model;

import java.io.Serializable;
import java.util.Date;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ErrorResponse implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    // HTTP Response Status Code
    private HttpStatus status;

    // General Error message
    private String message;
    private String errorMessage;

    // Error code
    private ErrorCode errorCode;

    private Date timestamp;
    private String returnCode;

    public ErrorResponse(String message, ErrorCode errorCode, String returnCode, HttpStatus status) {
        super();
        this.message = message;
        this.errorMessage = message;
        this.errorCode = errorCode;
        this.status = status;
        this.returnCode = returnCode;
        this.timestamp = new java.util.Date();
    }
}
