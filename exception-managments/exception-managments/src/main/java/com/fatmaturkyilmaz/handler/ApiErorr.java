package com.fatmaturkyilmaz.handler;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiErorr<E> {
	
	private Integer status;
	
	private Exception<E> exception;
}
