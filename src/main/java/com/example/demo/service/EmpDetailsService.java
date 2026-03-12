package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repo.EmpRepo;

@Service
public class EmpDetailsService implements UserDetailsService{
	
	@Autowired
	private EmpRepo repo;

	@Override
	// Spring Security calls this method and passes the login username i.e empname
	public UserDetails loadUserByUsername(String empname) throws UsernameNotFoundException {
		// username from login form is used to fetch Employee from DB ie. empname
		Employee emp=repo.findByEmpname(empname);
		
		if(emp==null) {
			throw new UsernameNotFoundException("Employee Not found");
		}
		return User
				.withUsername(emp.getEmpname())
				.password(emp.getPassword())
				.roles("EMPLOYEE")
				.build();
	}

}
