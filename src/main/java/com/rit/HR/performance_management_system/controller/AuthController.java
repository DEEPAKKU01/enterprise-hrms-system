package com.rit.HR.performance_management_system.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rit.HR.performance_management_system.dto.LoginRequest;
import com.rit.HR.performance_management_system.dto.LoginResponse;
import com.rit.HR.performance_management_system.entity.User;
import com.rit.HR.performance_management_system.repository.UserRepository;
import com.rit.HR.performance_management_system.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	JwtUtil jwtUtil;
	UserRepository urepo;
	PasswordEncoder passwordEncoder;

	
	
	public AuthController(JwtUtil jwtUtil, UserRepository urepo, PasswordEncoder passwordEncoder) {
		this.jwtUtil = jwtUtil;
		this.urepo = urepo;
		this.passwordEncoder = passwordEncoder;
	}
	
	
	//LOGIN API
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request)
	{
		User user = urepo.findByUsername(request.getUsername())
				.orElseThrow(()-> new RuntimeException("User not found"));
		
		if(! passwordEncoder.matches(request.getPassword(), user.getPassword()))
		{
			throw new RuntimeException("Invlid password");
		}
		
		String token = jwtUtil.generateToken(request.getUsername());
		return ResponseEntity.ok(new LoginResponse(token));
	}
	
	//REGISTER API
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody User user)
	{
		//check user already exist
		if(urepo.findByUsername(user.getUsername()).isPresent())
		{
			throw new RuntimeException("Username already exists ");
		}
		//DEFAULT ROLE
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		//DEFAULT ROLE
		if(user.getRole()==null) {
			user.setRole("EMPLOYEE");
		}
		
		urepo.save(user);
		return ResponseEntity.ok("user registered successfully");
	}
	

}
