package com.psm.boot.base.security.auth.ajax;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginRequest {
    private String username;
    private String userpwd;

    @JsonCreator
    public LoginRequest(@JsonProperty("username") String username, @JsonProperty("password") String pwd) {
        this.username = username;
        this.userpwd = pwd;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return userpwd;
    }
}
