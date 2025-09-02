package com.fatmatrukyilmaz.services.impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatmatrukyilmaz.dto.DtoAddress;
import com.fatmatrukyilmaz.dto.DtoCustomer;
import com.fatmatrukyilmaz.entities.Address;
import com.fatmatrukyilmaz.entities.Customer;
import com.fatmatrukyilmaz.repository.CustomerRepository;
import com.fatmatrukyilmaz.services.ICustomerService;

@Service
public class CustomerServiceImpl implements ICustomerService {
	@Autowired
	private CustomerRepository customerRepository;
	@Override
	public DtoCustomer findCustomerById(Long id) {
		DtoCustomer dtoCustomer=new DtoCustomer();
		DtoAddress dtoAddress = new DtoAddress();
		Optional<Customer> optional=customerRepository.findById(id);
		if(optional.isEmpty()) {
			return null;
		}
		Customer customer=optional.get();
		Address address=optional.get().getAddress();
		BeanUtils.copyProperties(customer, dtoCustomer);
		BeanUtils.copyProperties(address,dtoAddress);//veritabanındaki address'i dtoAddress e atanır.
		dtoCustomer.setAddress(dtoAddress);
		return dtoCustomer;
	}

}
