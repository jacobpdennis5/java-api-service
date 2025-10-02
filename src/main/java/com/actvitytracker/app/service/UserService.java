package com.actvitytracker.app.service;

import com.actvitytracker.app.model.Users;

public interface UserService {
	boolean existsByusername(String username);
	Users registerUser(Users user);
	Users authenticate(String username,String password);
}
