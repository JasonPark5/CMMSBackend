package com.psm.boot.base.security.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;

import lombok.Data;

@SuppressWarnings("serial")
@Data
public class RestOkResponse implements Serializable {

    public final long serialVersionUID = 1L;

    public int statusCode = HttpStatus.OK.value();
    public String returnMessage = "success";
    public Map<String, String> returnResult = new HashMap<String, String>();

    public RestOkResponse() {
        super();
    }

    public RestOkResponse(Map<String, String> returnResult) {
        super();
        this.returnResult = returnResult;
    }
}