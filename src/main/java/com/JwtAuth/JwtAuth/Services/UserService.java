package com.JwtAuth.JwtAuth.Services;


import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.JwtAuth.JwtAuth.Entity.User;
import com.JwtAuth.JwtAuth.Repository.UserRepository;

@Service
public class UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder encoder;
	
	public List<User> getUser(){
		return userRepository.findAll();
	}
	
	public User createUser(User user) {
		user.setUserid(UUID.randomUUID().toString());
		user.setPassword(encoder.encode(user.getPassword()));
		return userRepository.save(user);
	}
	
}