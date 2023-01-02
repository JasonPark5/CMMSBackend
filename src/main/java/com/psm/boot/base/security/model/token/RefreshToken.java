package com.psm.boot.base.security.model.token;

import java.util.List;
import java.util.Optional;

import javax.xml.bind.ValidationException;

import org.springframework.security.authentication.BadCredentialsException;

import com.psm.boot.base.security.exception.JwtExpiredTokenException;

/*import org.springframework.security.authentication.BadCredentialsException;*/
/*import com.she.security.exception.JwtExpiredTokenException;*/

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;

@SuppressWarnings("unchecked")
public class RefreshToken implements JwtToken {

    private Jws<Claims> claims;

    private RefreshToken(Jws<Claims> claims) {
        this.claims = claims;
    }

    /**
     * Creates and validates Refresh token
     *
     * @param token
     * @param signingKey
     *
     * @throws BadCredentialsException
     * @throws JwtExpiredTokenException
     *
     * @return
     * @throws ValidationException
     */
    public Optional<RefreshToken> create(RawAccessJwtToken token, String signingKey) throws ValidationException {
        Jws<Claims> claims = token.parseClaims(signingKey);

        List<String> scopes = claims.getBody().get("scopes", List.class);

        if (scopes == null || scopes.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(new RefreshToken(claims));
    }

    @Override
    public String getToken() {
        return null;
    }

    public Jws<Claims> getClaims() {
        return claims;
    }

    public String getJti() {
        return claims.getBody().getId();
    }

    public String getSubject() {
        return claims.getBody().getSubject();
    }
}
