package com.vivekSpringBoot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.vivekSpringBoot.model.MyUserDetails;
import com.vivekSpringBoot.model.UserDtls;
import com.vivekSpringBoot.repository.UserDtlsRepo;

@Service
public class MyUserDetailsService implements UserDetailsService{

	@Autowired
	private UserDtlsRepo userDtlsRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		UserDtls userDtls = userDtlsRepo.findByUsername(username);
		
		if(userDtls == null) {
			
			throw new UsernameNotFoundException("username not found");
		}
		
		return new MyUserDetails(userDtls);
	}

}
