package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity http) throws Exception{
		
		http
		.csrf(c->c.disable())
		.authorizeHttpRequests(auth->auth
				.requestMatchers("/register","/regEmp","/login")
				.permitAll()
				.anyRequest()
				.authenticated()
				)
		
		.formLogin(login->login
				.loginPage("/login")
				.loginProcessingUrl("/login")
				/*
				Login rule:
				- Spring Security expects "username" by default
				- If login form uses another name (empname), configure usernameParameter()
				*/
//				Spring Security reads username + password automatically 
		        // default username parameter is used
//				Tell Spring Security to read "empname" from login form as username
//                .usernameParameter("empname")   // IMPORTANT
//                .passwordParameter("password")
				.defaultSuccessUrl("/home", true)
				.failureUrl("/login?error=true")
				.permitAll()
				)
		
		.logout(logout->logout
				.logoutUrl("/logout")
				.logoutSuccessUrl("/login?logout=true")
				.permitAll()
				);
		
		return http.build();
		
		
	}
	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}


}
