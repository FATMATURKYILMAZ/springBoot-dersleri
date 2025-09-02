package com.fatmatrukyilmaz.services;

import com.fatmatrukyilmaz.dto.DtoHome;

public interface IHomeService {
	public DtoHome findHomeById(Long id);
}
