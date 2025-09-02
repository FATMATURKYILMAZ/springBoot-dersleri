package com.fatmaturkyilmaz.handler;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.fatmaturkyilmaz.exception.BaseException;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(value = {BaseException.class})
	public ResponseEntity<ApiErorr> handleBaseException(BaseException exception,WebRequest request){
		return ResponseEntity.badRequest().body(createApiError(exception.getMessage(), request));
	}
	

	public <E> ApiErorr<E> createApiError(E message,WebRequest request){
		ApiErorr<E> apiErorr=new ApiErorr<>();
		apiErorr.setStatus(HttpStatus.BAD_REQUEST.value());
		
		Exception<E> exception=new Exception<>();
		exception.setCreateTime(new Date());
		exception.setHostName(getHostName());
		exception.setPath(request.getDescription(false));
		exception.setMesseage(message);
		
		apiErorr.setException(exception);
		return apiErorr;
	}
	private String getHostName() {
		try {
			InetAddress.getLocalHost().getHostName();
		} catch (UnknownHostException e) {
			System.out.println("hata oluştu." + e.getMessage());
		}
		return null;
	}
}
