package com.vivekSpringBoot.service;

import com.vivekSpringBoot.dto.UserRequest;

public interface CustomUserService {

	public String doLogin(UserRequest userRequest);
	
}
