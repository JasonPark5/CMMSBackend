package com.psm.boot.base.database;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.zaxxer.hikari.HikariDataSource;

@Configuration 
@MapperScan(value="com.psm.boot", annotationClass=DefaultConnMapper.class, sqlSessionFactoryRef="defaultSqlSessionFactory") 
@EnableTransactionManagement 
@ConfigurationProperties
public class DefaultDatabaseConfig { 
	private static final Logger logger = LoggerFactory.getLogger(DefaultDatabaseConfig.class);
	
	@Value("${spring.default.datasource.dbms}")
	private String dbms;
	
	@Bean(name = "defaultDataSource", destroyMethod = "close") 
	@Primary 
	@ConfigurationProperties(prefix = "spring.default.datasource") 
	public DataSource defaultDataSource() { 
		return DataSourceBuilder.create().type(HikariDataSource.class).build(); 
	} 
	
	@Bean(name = "defaultSqlSessionFactory") 
	@Primary 
	public SqlSessionFactory defaultSqlSessionFactory(@Qualifier("defaultDataSource") DataSource defaultDataSource, ApplicationContext applicationContext) throws Exception { 
		SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean(); 
		sqlSessionFactoryBean.setDataSource(defaultDataSource); 
		sqlSessionFactoryBean.setConfigLocation(applicationContext.getResource("classpath:sqlmap/sqlmap-config.xml"));
		sqlSessionFactoryBean.setMapperLocations(applicationContext.getResources("classpath:sqlmap/"+dbms+"/**/*.xml")); 

		logger.debug("####################################");
		logger.debug("#  defaultSqlSessionFactory        #");
		logger.debug("####################################");
		
		return sqlSessionFactoryBean.getObject(); 
	} 
	
	@Bean(name = "defaultSqlSessionTemplate") 
	@Primary 
	public SqlSessionTemplate defaultSqlSessionTemplate(SqlSessionFactory defaultSqlSessionFactory) throws Exception { 
		return new SqlSessionTemplate(defaultSqlSessionFactory); 
	} 
	

	@Bean(name = "defaultTransactionManager")
	@Primary   
    public PlatformTransactionManager defaultTransactionManager(@Qualifier("defaultDataSource") DataSource defaultDataSource) {
        DataSourceTransactionManager transactionManager = new DataSourceTransactionManager(defaultDataSource);
        return transactionManager;
    }
}
