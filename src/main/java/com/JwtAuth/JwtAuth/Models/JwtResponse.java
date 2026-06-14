package com.JwtAuth.JwtAuth.Models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class JwtResponse{
	
	private String JwtToken;
    private String username;
    public JwtResponse() {
    }

    public JwtResponse(String token, String username) {
        this.JwtToken = token;
        this.username = username;
    }

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getJwtToken() {
		return JwtToken;
	}

	public void setJwtToken(String jwtToken) {
		JwtToken = jwtToken;
	}
	 public static JwtResponseBuilder builder() {
	        return new JwtResponseBuilder();
	    }

	    public static class JwtResponseBuilder {

	        private String token;
	        private String username;

	        public JwtResponseBuilder jwtToken(String token) {
	            this.token = token;
	            return this;
	        }

	        public JwtResponseBuilder username(String username) {
	            this.username = username;
	            return this;
	        }

	        public JwtResponse build() {
	            return new JwtResponse(token, username);
	        }
}}