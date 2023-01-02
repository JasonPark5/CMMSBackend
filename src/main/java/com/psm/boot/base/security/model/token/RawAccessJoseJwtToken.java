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

public class RawAccessJoseJwtToken implements JwtToken {
    private static Logger logger = LoggerFactory.getLogger(RawAccessJoseJwtToken.class);

    private String token;

    public RawAccessJoseJwtToken(String token) {
        this.token = token;
    }

    public JWTClaimsSet parseClaims(String signingKey) throws ValidationException {
        try {
            byte[] secretKey = signingKey.getBytes();
            // Configuring a JWT Processor
            ConfigurableJWTProcessor<SimpleSecurityContext> jwtProcessor = new DefaultJWTProcessor<SimpleSecurityContext>();
            JWKSource<SimpleSecurityContext> jweKeySource = new ImmutableSecret<SimpleSecurityContext>(secretKey);
            JWEKeySelector<SimpleSecurityContext> jweKeySelector = new JWEDecryptionKeySelector<SimpleSecurityContext>(JWEAlgorithm.DIR, EncryptionMethod.A128CBC_HS256, jweKeySource);
            jwtProcessor.setJWEKeySelector(jweKeySelector);
            return jwtProcessor.process(this.token, null);
        } catch (BadJWTException e) {
            if (e.getMessage().toLowerCase().contains("expired".toLowerCase())) {
                logger.error("#D#E#B#U#G# parseClaims  JWT Token is expired");
                // JWT Token expired
                throw new ValidationException("JWT Token expired", ExceptionCode.ACCESS_EXPIRED.errorCode());
            } else {
                logger.error("#D#E#B#U#G# parseClaims  Invalid JWT Token");
                // Invalid JWT token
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
