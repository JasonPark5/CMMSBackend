package com.psm.boot.base.security.model.token;

import java.text.ParseException;

import javax.xml.bind.ValidationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.BadJOSEException;
import com.nimbusds.jose.proc.JWEDecryptionKeySelector;
import com.nimbusds.jose.proc.JWEKeySelector;
import com.nimbusds.jose.proc.SimpleSecurityContext;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.proc.BadJWTException;
import com.nimbusds.jwt.proc.ConfigurableJWTProcessor;
import com.nimbusds.jwt.proc.DefaultJWTProcessor;
import com.psm.boot.base.security.exception.ExceptionCode;

public class RawRefreshJoseJwtToken implements JwtToken {

    @SuppressWarnings("unused")
    private static Logger LOGGER = LoggerFactory.getLogger(RawRefreshJoseJwtToken.class);

    private String token;

    public RawRefreshJoseJwtToken(String token) {
        this.token = token;
    }

    public JWTClaimsSet parseClaims(String signingKey) throws ValidationException {
        try {
            byte[] secretKey = signingKey.getBytes();
            ConfigurableJWTProcessor<SimpleSecurityContext> jwtProcessor = new DefaultJWTProcessor<SimpleSecurityContext>();
            JWKSource<SimpleSecurityContext> jweKeySource = new ImmutableSecret<SimpleSecurityContext>(secretKey);
            JWEKeySelector<SimpleSecurityContext> jweKeySelector = new JWEDecryptionKeySelector<SimpleSecurityContext>(
                    JWEAlgorithm.DIR, EncryptionMethod.A128CBC_HS256, jweKeySource);
            jwtProcessor.setJWEKeySelector(jweKeySelector);
            return jwtProcessor.process(this.token, null);
        } catch (BadJWTException e) {
            if (e.getMessage().toLowerCase().contains("expired".toLowerCase())) {
                throw new ValidationException("JWT Token expired", ExceptionCode.REFRESH_EXPIRED.errorCode());
            } else {
                throw new ValidationException("Invalid JWT token", ExceptionCode.INVALID.errorCode());
            }
        } catch (ParseException | BadJOSEException | JOSEException e) {
            throw new ValidationException("Invalid JWT token", ExceptionCode.INVALID.errorCode());
        }
    }

    @Override
    public String getToken() {
        return token;
    }
}
