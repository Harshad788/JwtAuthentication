package com.JwtAuth.JwtAuth.Services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.JwtAuth.JwtAuth.Entity.User;
import com.JwtAuth.JwtAuth.Repository.UserRepository;


@Service
public class CustomUserDetailService implements UserDetailsService{

	private UserRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		//load user from database
		User user=repo.findByEmail(username).orElseThrow(()-> new RuntimeException("User not found!!"));
		return user;
	}
	
}