package com.rit.HR.performance_management_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.rit.HR.performance_management_system.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {
	
	JwtAuthenticationFilter jwtFilter;

	
	public SecurityConfig(JwtAuthenticationFilter jwtFilter) {
		this.jwtFilter = jwtFilter;
	}

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)
	
	throws Exception {
		
		http.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth -> auth
				.requestMatchers("/api/auth/**").permitAll()
				// Attendance APIs
                .requestMatchers("/attendance/clock-in/**", "/attendance/clock-out/**")
                .hasAnyRole("EMPLOYEE", "ADMIN", "MANAGER")

               .requestMatchers("/attendance/**")
               .hasAnyRole("ADMIN", "MANAGER")
                
				.requestMatchers("/api/performance/**").hasRole("MANAGER")
				.requestMatchers("/api/employee/**").hasRole("ADMIN")
				.anyRequest().authenticated()
				)
		.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		
		return http.build();
		
	}
	
}
