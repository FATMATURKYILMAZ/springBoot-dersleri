package com.fatmatrukyilmaz.services;

import com.fatmatrukyilmaz.dto.DtoCustomer;

public interface ICustomerService {
	public DtoCustomer findCustomerById(Long id);
}
