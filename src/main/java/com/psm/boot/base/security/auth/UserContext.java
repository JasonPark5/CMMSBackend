package com.psm.boot.base.security.auth;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.GrantedAuthority;

import lombok.Data;

@Data
public class UserContext {
    private final String username;
    private final List<GrantedAuthority> authorities;
    private final String dispname;
    private final String expiredtime;
    private final String accessToken;
    private final String refreshToken;
    // 클라이언트아이피
    private final String clientip;

    private UserContext(String username, String dispname, String clientip, String expiredtime, String accessToken, String refreshToken, List<GrantedAuthority> authorities) {
        this.username = username;
        this.authorities = authorities;
        this.dispname = dispname;
        this.clientip = clientip;
        this.expiredtime = expiredtime;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

    public static UserContext create(String username, String dispname, String clientip, String expiredtime, String accessToken, String refreshToken, List<GrantedAuthority> authorities) {
        if (StringUtils.isBlank(username)) {
            // 사용자 id가 없습니다.
        	try
        	{
        		throw new IllegalArgumentException("사용자 id가 없습니다.");
        	} catch(IllegalArgumentException e) {
        		System.out.println("error");
        	}
        }
        if (StringUtils.isBlank(dispname)) {
            // 사용자 이름이 없습니다.
        	try
        	{
                throw new IllegalArgumentException("사용자 이름이 없습니다.");
        	} catch(IllegalArgumentException e) {
        		System.out.println("error");
        	}
        }
        return new UserContext(username, dispname, clientip, expiredtime, accessToken, refreshToken, authorities);
    }
}
