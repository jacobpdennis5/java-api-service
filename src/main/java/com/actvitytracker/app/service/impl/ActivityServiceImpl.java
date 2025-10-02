package com.actvitytracker.app.service.impl;

import com.actvitytracker.app.dto.ActivityDto;
import com.actvitytracker.app.model.Activity;
import com.actvitytracker.app.repository.ActivityRepository;
import com.actvitytracker.app.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class ActivityServiceImpl implements ActivityService{

	@Autowired private ActivityRepository activityRepository;
	
	@Override
	public Activity addActivity(ActivityDto dto,String userId) {
		Activity activity = new Activity();
		activity.setUserId(userId);
		activity.setTitle(dto.getTitle());
		activity.setDescription(dto.getDescription());
		activity.setStatus(dto.getStatus());
		activity.setCreatedAt(LocalDateTime.now());
		return activityRepository.save(activity);
	}

	@Override
	public Page<Activity> getActivityByUser(String userId, int page, int size){
		return activityRepository.findByUserId(userId,PageRequest.of(page, size));
	}
	
	@Override
	public void deleteActivity(String id) {
		activityRepository.deleteById(id);
	}
	
}
