package com.vivekSpringBoot.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class MyUserDetails implements UserDetails {

	@Autowired
	private UserDtls userDtls;
	
	public MyUserDetails (UserDtls userDtls){
		
		this.userDtls = userDtls;
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority("USER");       // here we have hard coded the Role of the User which is not recommended
		
		List<SimpleGrantedAuthority> list = new ArrayList<>();
		list.add(simpleGrantedAuthority);
		
		return list;
	}

	@Override
	public String getPassword() {
		
		return userDtls.getPassword();
	}

	@Override
	public String getUsername() {
		
		return userDtls.getUsername();
	}

	
	
	public UserDtls getUserDtls() {
		return userDtls;
	}

	public void setUserDtls(UserDtls userDtls) {
		this.userDtls = userDtls;
	}

	
	
}
