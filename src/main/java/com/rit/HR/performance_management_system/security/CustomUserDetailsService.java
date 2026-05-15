package com.rit.HR.performance_management_system.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.rit.HR.performance_management_system.entity.User;
import com.rit.HR.performance_management_system.repository.UserRepository;

@Service
public class CustomUserDetailsService  implements UserDetailsService{
	
	UserRepository urepo;

	public CustomUserDetailsService(UserRepository urepo) {
		this.urepo = urepo;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username)
			throws UsernameNotFoundException{
		
		User user = urepo.findByUsername(username)
				.orElseThrow(()-> new UsernameNotFoundException("User not found"));
		
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getUsername())
				.password(user.getPassword())
				.roles(user.getRole())
				.build();
	}
	

}
