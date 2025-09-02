package com.fatmatrukyilmaz.services;

import com.fatmatrukyilmaz.dto.DtoAddress;

public interface IAddressService {
	public DtoAddress findAddressById(Long id);
}
