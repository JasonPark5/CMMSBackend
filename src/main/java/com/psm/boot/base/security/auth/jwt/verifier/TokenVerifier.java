package com.psm.boot.base.security.auth.jwt.verifier;

public interface TokenVerifier {
    public boolean verify(String jti);
}
