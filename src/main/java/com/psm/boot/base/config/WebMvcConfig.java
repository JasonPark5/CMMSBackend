package com.psm.boot.base.config;

import java.io.File;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.cache.ehcache.EhCacheCacheManager;
import org.springframework.cache.ehcache.EhCacheManagerFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.navercorp.lucy.security.xss.servletfilter.XssEscapeServletFilter;
import com.psm.boot.base.utils.RequestMapper;

@Configuration
@EnableWebMvc
public class WebMvcConfig implements WebMvcConfigurer {	

//    private static final Logger logger = LoggerFactory.getLogger(WebMvcConfig.class);
    
	@Value("${spring.profiles.active}")
	private String active;
    @Value("${lang.jsonUrl}")
    private String jsonUrl;
    @Value("${lang.jsonFilePath}")
    private String jsonPath;
    
    @Bean
    public WebMvcConfigurer webMvcConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                		.allowedOrigins("http://localhost:50013", "http://10.10.11.6:51013", "http://52.78.11.36/")
                		.allowedMethods("*")
                        .allowCredentials(true)
                        .maxAge(3600);
            }
        };
    }
    

    @Bean
    public MappingJackson2HttpMessageConverter mappingJackson2HttpMessageConverter() {
        MappingJackson2HttpMessageConverter jsonConverter = new MappingJackson2HttpMessageConverter();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        jsonConverter.setObjectMapper(objectMapper);
        jsonConverter.setDefaultCharset(null);
        return jsonConverter;
    }

//    @Override
//    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
//        converters.add(htmlEscapingConverter());
//    }
//    private HttpMessageConverter<?> htmlEscapingConverter() {
//        ObjectMapper objectMapper = new ObjectMapper();
//        objectMapper.getFactory().setCharacterEscapes(new HTMLCharacterEscapes());
//
//        return new MappingJackson2HttpMessageConverter(objectMapper);
//    }

    /**
     * get Query string mapper를 bean에 등록
     * 
     * @return
     */
    @Bean
    public RequestMapper requestMapper() {
        return new RequestMapper();
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/resources/**").addResourceLocations("/resources/");
        registry.addResourceHandler("/image/**").addResourceLocations("classpath:/static/image/");

//        if (!"local".equals(active)) {
//            File dir = new File(jsonPath);
//            registry.addResourceHandler("/json/lang/**").addResourceLocations(jsonUrl + dir.getAbsolutePath() + "/");
////        	logger.debug("## local x" + jsonUrl + dir.getAbsolutePath() + "/");
//        } else {
//            registry.addResourceHandler("/json/lang/**").addResourceLocations(jsonUrl);
////        	logger.debug("## local" + jsonUrl);
//        }
////        registry.addResourceHandler("/json/lang/**").addResourceLocations(new String[] {"classpath:/static/lang/", "file:///"});

        registry.addResourceHandler("/json/lang/**").addResourceLocations("classpath:/static/lang/");

    }

    /**
     * ehCache Config
     * 
     * @return
     */
    @Bean
    public EhCacheManagerFactoryBean ehCacheManagerFactoryBean() {
        EhCacheManagerFactoryBean ehCacheManagerFactoryBean = new EhCacheManagerFactoryBean();
        ehCacheManagerFactoryBean.setConfigLocation(new ClassPathResource("ehcache.xml"));
        ehCacheManagerFactoryBean.setShared(true);
        return ehCacheManagerFactoryBean;
    }

    @Bean
    public EhCacheCacheManager ehCacheCacheManager(EhCacheManagerFactoryBean ehCacheManagerFactoryBean) {
        EhCacheCacheManager ehCacheCacheManager = new EhCacheCacheManager();
        ehCacheCacheManager.setCacheManager(ehCacheManagerFactoryBean.getObject());
        return ehCacheCacheManager;
    }

	/**
	 * json XSS filter
	 */
    @Bean
    public FilterRegistrationBean<XssEscapeServletFilter> filterRegistrationBean() {
        FilterRegistrationBean<XssEscapeServletFilter> filterRegistration = new FilterRegistrationBean<>();
        filterRegistration.setFilter(new XssEscapeServletFilter());
        filterRegistration.setOrder(1);
        filterRegistration.addUrlPatterns("/*");

        return filterRegistration;
    }
}
