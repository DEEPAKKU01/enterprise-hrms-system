package com.rit.HR.performance_management_system.dto;

import lombok.Data;

@Data
public class ApiResponse {
	
	boolean success;
	String message;
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	

}
