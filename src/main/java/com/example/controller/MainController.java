package com.example.controller;
 
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//in micreservice allways return response entity
@RestController
@RequestMapping("/eclient1")
@CrossOrigin
public class MainController {
	@GetMapping("/test")
	public String f1() {
		return "Welcome to eureka client1";
		
	}
}
 
 