package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repo.EmpRepo;

@Service
public class EmpService {
	
	@Autowired
	private EmpRepo repo;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	
	public void regEmp(Employee emp) {
		emp.setPassword(passwordEncoder.encode(emp.getPassword()));
		repo.save(emp);
	}
	


}


