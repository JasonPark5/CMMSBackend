package com.psm.boot.base.config;

import java.util.Arrays;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

public class CustomCorsFilter extends CorsFilter {

    public CustomCorsFilter() {
        super(configurationSource());
    }

    private static UrlBasedCorsConfigurationSource configurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        /**
         * spring boot 2.4 & Spring framework 5.1 이상 사용하게 될 시에 AllowCredentials가 true이면서 AllowedOrigin가 ALL 일 수가 없음
         * 따라서 다음과 같이 Frontend 주소를 기입하여 사용
         * */
        config.addAllowedOrigin("http://andami.kr");
        config.addAllowedOrigin("http://localhost:10013");
        config.addAllowedOrigin("http://localhost:20013");
        config.addAllowedOrigin("https://cmms-m.andami.kr");
        config.addAllowedOrigin("https://cmms.andami.kr");
        config.addAllowedHeader("*");
        config.setMaxAge(36000L);
        config.setAllowedMethods(Arrays.asList("GET", "HEAD", "POST", "PUT", "DELETE", "OPTIONS"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}