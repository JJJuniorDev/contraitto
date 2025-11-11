package com.contratto.contraitto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"Repository"})
@EntityScan(basePackages = {"model"})
@ComponentScan(basePackages = {"com.contratto.contraitto",
		"security",
		"controller", 
		"dto",
		"mapper",
		"model",
		"enums",
		"repository",
		"service", 
		"dataLoading"})
public class ContraittoApplication {

	
	public static void main(String[] args) {
		SpringApplication.run(ContraittoApplication.class, args);
	}

}
