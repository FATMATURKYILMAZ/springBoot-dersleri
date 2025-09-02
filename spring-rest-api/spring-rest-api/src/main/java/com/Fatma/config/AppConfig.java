package com.Fatma.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.Fatma.model.Employee;

@Configuration
public class AppConfig {
	
	@Bean
	public List<Employee> employeeList(){
		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(new Employee("1","Enes","Bayram"));
		employeeList.add(new Employee("2","Fatma","Türkyılmaz"));
		employeeList.add(new Employee("3","Mauro","Icardi"));
		employeeList.add(new Employee("4","Kerem","Demirbay"));
		employeeList.add(new Employee("5","Yunus","Akgün"));
		
		return employeeList;
	}
}
