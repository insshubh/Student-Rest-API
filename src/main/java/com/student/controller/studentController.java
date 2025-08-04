package com.student.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/student")
public class studentController {

	@GetMapping("/hello")
	public String hello() {
		return "Hello, Student!";
	}
	
}
