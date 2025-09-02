package com.fatmaturkyilmaz.service.impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatmaturkyilmaz.dto.DtoDepartment;
import com.fatmaturkyilmaz.dto.DtoEmplyee;
import com.fatmaturkyilmaz.exception.BaseException;
import com.fatmaturkyilmaz.exception.ErrorMesage;
import com.fatmaturkyilmaz.exception.MessageType;
import com.fatmaturkyilmaz.model.Department;
import com.fatmaturkyilmaz.model.Employee;
import com.fatmaturkyilmaz.repository.EmployeeRepository;
import com.fatmaturkyilmaz.service.IEmployeeService;

@Service
public class EmployeeServiceImpl implements IEmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public DtoEmplyee findEmployeeById(Long id) {
		DtoEmplyee dtoEmployee=new DtoEmplyee();
		DtoDepartment dtoDepartment=new DtoDepartment();
		Optional<Employee> optional=employeeRepository.findById(id);
		if (optional.isEmpty()) {
			throw new BaseException(new ErrorMesage(MessageType.NO_RECORD_EXIST,id.toString()));
		}
		Employee employee=optional.get();
		Department department=employee.getDepartment();
		BeanUtils.copyProperties(employee, dtoEmployee);
		BeanUtils.copyProperties(department, dtoDepartment);
		
		dtoEmployee.setDepartment(dtoDepartment);
		
		return dtoEmployee;
	}

}
