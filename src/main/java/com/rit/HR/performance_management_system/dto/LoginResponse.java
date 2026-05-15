package com.rit.HR.performance_management_system.dto;

import lombok.Data;

@Data
public class LoginResponse {
	
	String token;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public LoginResponse(String token) {
		this.token = token;
	}
	

}
