package com.vivekSpringBoot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vivekSpringBoot.model.UserDtls;

public interface UserDtlsRepo extends JpaRepository<UserDtls, Integer> {

	UserDtls findByUsername(String username);
	
}
