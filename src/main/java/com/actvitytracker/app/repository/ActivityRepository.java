package com.actvitytracker.app.repository;

import com.actvitytracker.app.model.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface ActivityRepository extends MongoRepository<Activity, String> {
	Page<Activity> findByUserId(String userId, Pageable pageable);
}
