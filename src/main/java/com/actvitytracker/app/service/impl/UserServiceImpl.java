package com.actvitytracker.app.service.impl;

import com.actvitytracker.app.model.Users;
import com.actvitytracker.app.repository.UserRepository;
import com.actvitytracker.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

	@Autowired private UserRepository userRepository;
	@Autowired private PasswordEncoder passwordEncoder;
	
	@Override
	public boolean existsByusername(String username) {
		return userRepository.existsByUsername(username);
	}
	
	@Override
	public Users registerUser(Users user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}
	
	@Override
	public Users authenticate(String username, String rawPassword) {
		Users user = userRepository.findByUsername(username);
		if(user != null && passwordEncoder.matches(rawPassword, user.getPassword())) {
			return user;
		}
		return null;
	}
}
