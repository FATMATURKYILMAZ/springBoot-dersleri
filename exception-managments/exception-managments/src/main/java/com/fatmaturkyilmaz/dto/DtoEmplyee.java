package com.fatmaturkyilmaz.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoEmplyee {
	private Long id;
	
	private String name;
	
	private DtoDepartment department;
}
