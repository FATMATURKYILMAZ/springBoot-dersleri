package com.fatmatrukyilmaz.starter;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.fatmatrukyilmaz.configuration.GlobalProperties;


@SpringBootApplication(scanBasePackages = "com.fatmatrukyilmaz")
@EntityScan(basePackages = {"com.fatmatrukyilmaz"})
@ComponentScan(basePackages = {"com.fatmatrukyilmaz"})
@EnableJpaRepositories(basePackages = {"com.fatmatrukyilmaz"})
@EnableConfigurationProperties(value = GlobalProperties.class)
//@PropertySource(value = "classpath:app.properties")
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataJpaApplication.class, args);
	}

}
