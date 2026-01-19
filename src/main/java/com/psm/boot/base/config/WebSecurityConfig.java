package com.psm.boot.base.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.psm.boot.base.security.auth.jwt.JwtJoseAuthenticationProvider;
import com.psm.boot.base.security.auth.jwt.JwtJoseTokenAuthenticationProcessingFilter;
import com.psm.boot.base.security.auth.jwt.SkipPathRequestMatcher;
import com.psm.boot.base.security.auth.jwt.extractor.TokenExtractor;
import com.psm.boot.base.security.controller.RestAuthenticationEntryPoint;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    public static final String PATH_PREFIX = "";
    public static final String JWT_TOKEN_HEADER_PARAM = "X-Authorization";
    public static final String LANG_ENTRY_POINT = PATH_PREFIX + "/api/system/langs";
    public static final String FORM_BASED_LOGIN_ENTRY_POINT = PATH_PREFIX + "/api/auth/login";
    public static final String FORM_BASED_LOGOUT_ENTRY_POINT = PATH_PREFIX + "/api/auth/logout";
    public static final String FORM_BASED_LOGIN_CHANGEPWD_POINT = PATH_PREFIX + "/api/auth/user/changepw";
    public static final String FORM_BASED_LOGIN_NEXT_CHANGEPWD_POINT = PATH_PREFIX + "/api/auth/user/nextChangePw";
    public static final String TOKEN_REFRESH_ENTRY_POINT = PATH_PREFIX + "/api/auth/refresh";
    public static final String TOKEN_BASED_AUTH_ENTRY_POINT = PATH_PREFIX + "/api/**";
    public static final String OPENAPI_ENTRY_POINT = PATH_PREFIX + "/api/openapi/**";
    public static final String FORM_BASED_LOGIN_ENTRY_POINT_PARTNER = PATH_PREFIX + "/api/auth/partner/login";
    public static final String TOKEN_REFRESH_ENTRY_POINT_PARTNER = PATH_PREFIX + "/api/auth/partner/refresh";
    public static final String FORM_BASED_LOGIN_CHANGEPWD_POINT_PARTNER = PATH_PREFIX + "/api/auth/partner/changepw";
    public static final String FORM_BASED_LOGIN_CHANGEPWD_POINT_PARTNER_CHGID = PATH_PREFIX + "/api/mdm/cim/vendor/chgId";
    public static final String FORM_BASED_LOGIN_NEXT_CHANGEPWD_POINT_PARTNER = PATH_PREFIX + "/api/auth/partner/nextChangePw";
    public static final String VOD_END_POINT = PATH_PREFIX + "/api/com/fileToVods/**";

    @Autowired
    private RestAuthenticationEntryPoint authenticationEntryPoint;

    @Autowired
    private AuthenticationFailureHandler failureHandler;

    @Autowired
    private JwtJoseAuthenticationProvider jwtAuthenticationProvider;

    @Autowired
    private TokenExtractor tokenExtractor;

    @Autowired
    private JwtSettings jwtSettings;

    @Autowired
    private AuthenticationManager authenticationManager;

    protected JwtJoseTokenAuthenticationProcessingFilter buildJwtTokenAuthenticationProcessingFilter() throws Exception {
        List<String> pathsToSkip = Arrays.asList(
        		TOKEN_REFRESH_ENTRY_POINT, 
        		LANG_ENTRY_POINT, 
        		FORM_BASED_LOGIN_ENTRY_POINT,
                FORM_BASED_LOGOUT_ENTRY_POINT,
        		OPENAPI_ENTRY_POINT,
        		FORM_BASED_LOGIN_CHANGEPWD_POINT, 
        		FORM_BASED_LOGIN_NEXT_CHANGEPWD_POINT,
        		FORM_BASED_LOGIN_ENTRY_POINT_PARTNER, 
        		TOKEN_REFRESH_ENTRY_POINT_PARTNER,
        		FORM_BASED_LOGIN_CHANGEPWD_POINT_PARTNER,
        		FORM_BASED_LOGIN_CHANGEPWD_POINT_PARTNER_CHGID,
        		FORM_BASED_LOGIN_NEXT_CHANGEPWD_POINT_PARTNER,
        		VOD_END_POINT);

        SkipPathRequestMatcher matcher = new SkipPathRequestMatcher(pathsToSkip, TOKEN_BASED_AUTH_ENTRY_POINT);
        JwtJoseTokenAuthenticationProcessingFilter filter = new JwtJoseTokenAuthenticationProcessingFilter(failureHandler, tokenExtractor, jwtSettings, matcher);
        filter.setAuthenticationManager(this.authenticationManager);
        return filter;
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) {
        auth.authenticationProvider(jwtAuthenticationProvider);
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable() // We don't need CSRF for JWT based authentication
                .exceptionHandling().authenticationEntryPoint(this.authenticationEntryPoint)
                .and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and().authorizeRequests().antMatchers(FORM_BASED_LOGIN_ENTRY_POINT).permitAll() // Login
                .and().authorizeRequests().antMatchers(FORM_BASED_LOGIN_CHANGEPWD_POINT).permitAll()
                .and().authorizeRequests().antMatchers(FORM_BASED_LOGOUT_ENTRY_POINT).permitAll()
                .antMatchers(LANG_ENTRY_POINT).permitAll()
                .antMatchers(TOKEN_REFRESH_ENTRY_POINT).permitAll()
                .antMatchers(OPENAPI_ENTRY_POINT).permitAll()
                .antMatchers(FORM_BASED_LOGIN_NEXT_CHANGEPWD_POINT).permitAll()
                .antMatchers(FORM_BASED_LOGIN_ENTRY_POINT_PARTNER).permitAll()
                .antMatchers(FORM_BASED_LOGIN_CHANGEPWD_POINT_PARTNER).permitAll()
                .antMatchers(FORM_BASED_LOGIN_CHANGEPWD_POINT_PARTNER_CHGID).permitAll()
                .antMatchers(TOKEN_REFRESH_ENTRY_POINT_PARTNER).permitAll()
                .antMatchers(FORM_BASED_LOGIN_NEXT_CHANGEPWD_POINT_PARTNER).permitAll()
                .antMatchers(VOD_END_POINT).permitAll()
                .antMatchers("/resources/**").permitAll()
                .and().authorizeRequests().antMatchers(TOKEN_BASED_AUTH_ENTRY_POINT).authenticated()
                .and().addFilterBefore(new CustomCorsFilter(), UsernamePasswordAuthenticationFilter.class).addFilterBefore(buildJwtTokenAuthenticationProcessingFilter(), UsernamePasswordAuthenticationFilter.class);
    }
}
