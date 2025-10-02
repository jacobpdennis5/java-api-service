package com.actvitytracker.app.controller;

import com.actvitytracker.app.dto.ActivityDto;
import com.actvitytracker.app.model.Activity;
import com.actvitytracker.app.model.Users;
import com.actvitytracker.app.service.ActivityService;
import com.actvitytracker.app.utilities.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins="http://localhost:3000")
@RestController
@RequestMapping("/api/activities")
public class ActivityController {

	@Autowired private ActivityService activityService;
	@Autowired private JwtUtils jwtUtils;
	
	@PostMapping("/add")
	public ResponseEntity<Activity> addActivity(@RequestHeader("Authorization") String token, @RequestBody ActivityDto dto){
		String userId = jwtUtils.getUsernameFromToken(token.substring(7));
		
		return ResponseEntity.ok(activityService.addActivity(dto, userId));
	}
	
	@GetMapping
	public ResponseEntity<Page<Activity>> getActivity(@RequestHeader("Authorization") String token, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size){
		String userId = jwtUtils.getUsernameFromToken(token.substring(7));
		return ResponseEntity.ok(activityService.getActivityByUser(userId,page,size));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteActivity(@PathVariable String id){
		activityService.deleteActivity(id);
		return ResponseEntity.ok("Activity Deleted");
	}
}
