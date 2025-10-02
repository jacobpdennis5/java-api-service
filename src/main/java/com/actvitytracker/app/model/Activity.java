package com.actvitytracker.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection="activities")
public class Activity {

	@Id
	private String id;
	private String userId;
	private String title;
	private String description;
	private String status; //Pending, InProgress, Completed
	private LocalDateTime createdAt;
	
	public Activity() {
		
	}
	
	public Activity(String userId, String title, String description, String status,
			LocalDateTime createdAt) {
		super();
		this.userId = userId;
		this.title = title;
		this.description = description;
		this.status = status;
		this.createdAt = createdAt;
	}
	
	public Activity(String id, String userId, String title, String description, String status,
			LocalDateTime createdAt) {
		super();
		this.id = id;
		this.userId = userId;
		this.title = title;
		this.description = description;
		this.status = status;
		this.createdAt = createdAt;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
}
