package com.vivekSpringBoot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.vivekSpringBoot.dto.UserRequest;

@Service
public class CustomUserServiceImpl implements CustomUserService {

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JWTService jWTService;
	
	@Override
	public String doLogin(UserRequest userRequest) {
		
		Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userRequest.getUsername(),userRequest.getPassword()));
		
		if(authenticate.isAuthenticated()) {
			
			String token = jWTService.generateToken(userRequest.getUsername());
			
			return token;
		}
		
		return null;
	}

}
