package com.vivekSpringBoot.config;

// password is 1234 for all username

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private UserDetailsService userDetailsService;
	
	@Autowired
	private JWTFilter jwtFilter;
	
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain filterchain(HttpSecurity httpSecurity) throws Exception {
		
		// use this for basic authentication security
		
 //       httpSecurity.csrf(customizer -> customizer.disable());   // this is lambda expression // study anonymous Class to know more about this line
		
//		httpSecurity.authorizeHttpRequests(request -> request.requestMatchers("login", "register").permitAll().anyRequest().authenticated());
		
//		httpSecurity.httpBasic(Customizer.withDefaults());        // type of authentication
		
		
		// use this for JWT Token authentication security
		
		httpSecurity.csrf(customizer -> customizer.disable())
		.authorizeHttpRequests(request -> request.requestMatchers("login","register").permitAll().anyRequest().authenticated())
		.httpBasic(Customizer.withDefaults())
		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))                                  // Note : this is stateless
		.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);                                  // NOTE: JWTFilter will run before UsernamePasswordAuthenticationFilter
		
		
		return httpSecurity.build();
	}
	
	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
//		daoAuthenticationProvider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());                       // we have used NoOpPasswordEncoder to avoid encryption of password // this is not recommended
		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
		daoAuthenticationProvider.setUserDetailsService(userDetailsService);
		
		return daoAuthenticationProvider;
	}
	
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		
		return configuration.getAuthenticationManager();
	}
	
}
