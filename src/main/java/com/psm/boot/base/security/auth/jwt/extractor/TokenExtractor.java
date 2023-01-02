package com.psm.boot.base.security.auth.jwt.extractor;

public interface TokenExtractor {
    public String extract(String payload);
}
