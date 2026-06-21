package com.employee.exception;

import org.springframework.http.HttpStatus;

public class ResouceNotFoundExceprion extends RuntimeException { 
	
	private String massage;
	private HttpStatus status;
	
	public ResouceNotFoundExceprion(String massage) {
		super();
		this.massage = massage;
		this.status = HttpStatus.NOT_FOUND;
		}

	public String getMassage() {
		return massage;
	}

	public void setMassage(String massage) {
		this.massage = massage;
	}

	public HttpStatus getStatus() {
		return status;
	}

	public void setStatus(HttpStatus status) {
		this.status = status;
	}
}
