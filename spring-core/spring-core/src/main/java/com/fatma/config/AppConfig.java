package com.fatma.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fatma.model.User;
import com.fatma.services.UserServices;


@Configuration
public class AppConfig {
	
	@Bean
	public userService main(String[] args) {
		userService userService=new UserServices();
		
		List<User> userList=new ArrayList<>();
		userList.add(new User("Fatma"));
		userList.add(new User("Seda"));
		
		userService.setUserList(userList);
		return userService;
	}
}
