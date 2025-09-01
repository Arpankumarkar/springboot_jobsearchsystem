package com.jss.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jss.authservice.dto.AuthRequest;
import com.jss.authservice.dto.AuthResponse;
import com.jss.authservice.model.User;
import com.jss.authservice.security.JwtUtils;
import com.jss.authservice.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private UserService userService;

	@Autowired
	private JwtUtils jwtUtils;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody AuthRequest request){
		
		User u = new User();
		u.setUsername(request.getUsername());
		u.setPassword(request.getPassword());
		u.setRole(request.getRole()== null ? "ROLE-USER" : request.getRole());
		u.setEmail(request.getEmail());
		
		User saved =  userService.register(u);
		return ResponseEntity.ok(saved);
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody AuthRequest request){
		
		User u = userService.findByUsername(request.getUsername());
		if (u ==null) return ResponseEntity.status(401).body("Invalid credential");
		if(!encoder.matches(request.getPassword(), u.getPassword()))
			
			return ResponseEntity.status(401).body("Invalid credential");
		String token = jwtUtils.generateToken(u.getUsername());
		return ResponseEntity.ok(new AuthResponse(token));
		
	}
	
	
	
	
	
}
