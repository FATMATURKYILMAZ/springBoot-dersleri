package com.fatmaturkyilmaz.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatmaturkyilmaz.controller.RestEmployeeController;
import com.fatmaturkyilmaz.dto.DtoEmplyee;
import com.fatmaturkyilmaz.service.IEmployeeService;

@RestController
@RequestMapping("/rest/api/employee")
public class RestEmployeeControllerImpl implements RestEmployeeController {
	
	@Autowired
	private IEmployeeService employeeService;
	
	@GetMapping("/list/{id}")

	@Override
	public DtoEmplyee findEmployeeController(@PathVariable(value = "id")  Long id) {
		// TODO Auto-generated method stub
		return employeeService.findEmployeeById(id);
	}}
