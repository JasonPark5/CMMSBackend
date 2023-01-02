package com.psm.boot.base.security.model;

import java.io.Serializable;

public class AuthRequestInfoParam implements Serializable {

    private static final long serialVersionUID = 1L;

    private String clientIP;
    private String connService;

    public static class Builder {
        private String clientIP = "";
        private String connService = "";

        public Builder() {
        }

        public Builder setClientIP(String clientIP) {
            this.clientIP = clientIP;
            return this;
        }

        public Builder setConnService(String connService) {
            this.connService = connService;
            return this;
        }

        public AuthRequestInfoParam build() {
            return new AuthRequestInfoParam(this);
        }

    }

    private AuthRequestInfoParam(Builder builder) {
        this.clientIP = builder.clientIP;
        this.connService = builder.connService;
    }

    public String getClientIP() {
        return clientIP == null ? "" : clientIP;
    }

    public String getConnService() {
        return connService == null ? "" : connService;
    }
}