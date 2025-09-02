package com.fatmaturkyilmaz.starter;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan(basePackages = {"com.fatmaturkyilmaz"} )
@EnableJpaRepositories(basePackages = {"com.fatmaturkyilmaz"} )
@ComponentScan(basePackages = {"com.fatmaturkyilmaz"})
@SpringBootApplication
public class ExceptionManagmentStarter {

	public static void main(String[] args) {
		SpringApplication.run(ExceptionManagmentStarter.class, args);
	}
	 
	

}
