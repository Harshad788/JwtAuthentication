package com.JwtAuth.JwtAuth.Controllers;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.JwtAuth.JwtAuth.Entity.User;
import com.JwtAuth.JwtAuth.Services.UserService;

@RestController
public class HomeController{
	@Autowired
	private UserService service;
	
	@GetMapping("/home")
	public List<User> home() {
		return service.getUser();
	}
	
	@GetMapping("/current-user")
	public String getuser(Principal principal) {
		return principal.getName();
	}
	
}