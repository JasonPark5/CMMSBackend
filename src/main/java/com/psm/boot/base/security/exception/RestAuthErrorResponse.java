package com.psm.boot.base.security.exception;

import lombok.Data;

@Data
public class RestAuthErrorResponse implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private int statusCode;
    private String errorMessage;
    private String returnCode;
}
