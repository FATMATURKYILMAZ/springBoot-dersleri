package com.fatmatrukyilmaz.controller;

import com.fatmatrukyilmaz.dto.DtoCustomer;

public interface ICustomerController {
 public DtoCustomer findCustomerById(Long id);
}
