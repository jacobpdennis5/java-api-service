package com.actvitytracker.app.service;

import com.actvitytracker.app.dto.ActivityDto;
import com.actvitytracker.app.model.Activity;
import org.springframework.data.domain.Page;

public interface ActivityService {
	Activity addActivity(ActivityDto dto, String userID);
	Page<Activity> getActivityByUser(String userId, int page, int size);
	void deleteActivity(String id);
}
