package com.vivekSpringBoot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vivekSpringBoot.dto.UserRequest;
import com.vivekSpringBoot.service.CustomUserService;

@RestController
//  @RequestMapping("/jwt")
public class HomeController {

	@Autowired
	private CustomUserService customUserService;
	
	// here we generate JWT Token
	@GetMapping("/login")
	public ResponseEntity<Object> login(@RequestBody UserRequest userRequest) {
		
		String token = customUserService.doLogin(userRequest);
		
		if(token==null) {
			
			return new ResponseEntity<>("Invalid Credentials",HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<Object>(token,HttpStatus.OK);
	}
	
	
	// required JWT Token to access this service
	@RequestMapping("/sport")
	public ResponseEntity<String> sportName() {
		
		return new ResponseEntity<>("Cricket", HttpStatus.OK);
	}
	
	
	// required JWT Token to access this service
	@RequestMapping("/movie")
	public ResponseEntity<String> movieName() {
		
		return new ResponseEntity<>("Baahubali", HttpStatus.OK);
	}
	
}
