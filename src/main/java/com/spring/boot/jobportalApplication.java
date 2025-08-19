package com.spring.boot;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.scheduling.annotation.EnableScheduling;



@SpringBootApplication
@EnableScheduling
@ComponentScan(basePackages = "com.spring")
@EntityScan( basePackages = {"com.spring"} )
@EnableJpaRepositories("com.spring.dao.impl")
public class jobportalApplication extends SpringBootServletInitializer{

	public static void main(String[] args) {
		SpringApplication.run(jobportalApplication.class, args);
	}

}
