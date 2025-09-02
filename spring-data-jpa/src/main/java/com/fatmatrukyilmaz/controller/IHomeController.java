package com.fatmatrukyilmaz.controller;

import com.fatmatrukyilmaz.dto.DtoHome;

public interface IHomeController {
	public DtoHome findHomeById(Long id);
}
