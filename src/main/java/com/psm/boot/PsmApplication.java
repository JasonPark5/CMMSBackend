package com.psm.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class PsmApplication {

	public static void main(String[] args) {
		SpringApplication.run(PsmApplication.class, args);
	}

}
