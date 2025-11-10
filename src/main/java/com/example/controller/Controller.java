package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

	
	  @GetMapping("/d")
	    public String hello() {
	        return "Hello from Dockerized Spring Boot App!";
	    }
}
