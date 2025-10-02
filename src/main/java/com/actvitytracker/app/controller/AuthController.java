package com.actvitytracker.app.controller;

import com.actvitytracker.app.dto.JwtResponse;
import com.actvitytracker.app.dto.LoginRequest;
import com.actvitytracker.app.model.Users;
import com.actvitytracker.app.service.UserService;
import com.actvitytracker.app.utilities.JwtUtils;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins="http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired private UserService userService;
	@Autowired private JwtUtils jwtUtils;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody Users user){
		if(userService.existsByusername(user.getUsername())) {
			return ResponseEntity.badRequest().body("Username already exists");
		}
		userService.registerUser(user);
		return ResponseEntity.ok("User Registered Successfully");
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request){
		Users user = userService.authenticate(request.getUsername(),request.getPassword());
		if(user == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
		}
		String token = jwtUtils.generateToken(user.getUsername());
		Map<String,String> response = new HashMap<>();
		response.put("token", token);
		return ResponseEntity.ok(response);
	}
	
}
