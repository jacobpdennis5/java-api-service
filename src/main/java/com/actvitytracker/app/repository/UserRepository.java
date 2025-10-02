package com.actvitytracker.app.repository;

import com.actvitytracker.app.model.Users;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<Users, String>{
	
	Users findByUsername(String username);
	boolean existsByUsername(String username);
	
	
}
