package com.fatma.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.fatma.config.AppConfig;
import com.fatma.model.User;
import com.fatma.services.UserServices;

public class MainClass {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		UserServices userService = context.getBean(UserServices.class);
		
		for (User user : userService.getUserList()) {
			System.out.println(user);
		}
	}

}
