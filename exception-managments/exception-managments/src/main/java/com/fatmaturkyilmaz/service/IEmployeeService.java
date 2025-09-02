package com.fatmaturkyilmaz.service;

import com.fatmaturkyilmaz.dto.DtoEmplyee;

public interface IEmployeeService {
	public DtoEmplyee findEmployeeById(Long id);
}
