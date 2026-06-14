package com.JwtAuth.JwtAuth.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.JwtAuth.JwtAuth.Entity.User;

public interface UserRepository extends JpaRepository<User,String>{
	public Optional<User> findByEmail(String email);
}