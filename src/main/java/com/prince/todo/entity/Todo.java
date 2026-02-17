package com.prince.todo.entity;

import java.time.LocalDateTime;

public class Todo {
	
	private Long id;
	private String title;
	private boolean completed;
	private LocalDateTime createdAt;
	
	
	public Todo() { }
	
	public Long getID() { return id; }
	public String getTitle() { return title; }
	public boolean isCompleted() { return completed; }
	public LocalDateTime getCreatedAt() { return LocalDateTime.now(); }
	
	public void setID(Long id) { this.id = id; }
	public void setTitle(String title) { this.title = title; }
	public void setCompleted(boolean completed) { this.completed = completed; }
	public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
