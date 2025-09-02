package com.fatmaturkyilmaz.exception;

public class BaseException extends RuntimeException {
	public BaseException() {
	}
	
	public BaseException(ErrorMesage errorMesage) {
		super(errorMesage.prepareErrorMesseage());
	}
}
