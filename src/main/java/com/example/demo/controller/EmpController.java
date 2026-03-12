package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmpService;


@Controller
public class EmpController {
	
	@Autowired
	private EmpService service;

	@GetMapping("/register")
	public String Register(Model model) {
		 model.addAttribute("emp",new Employee());
		return "register";
	}
	
	// form fields must match Employee entity properties
	@PostMapping("/regEmp")
	public String regEmployee(@ModelAttribute Employee emp) {
		service.regEmp(emp);
		return "redirect:/login";
	}
	
	@GetMapping("/login")
	public String login() {
		return "login";
	}

	
	@GetMapping("/home")
	public String home() {
		return "home";
	}
}
