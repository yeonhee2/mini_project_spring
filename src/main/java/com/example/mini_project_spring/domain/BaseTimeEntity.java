package com.example.mini_project_spring.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class BaseTimeEntity {
	
	@Column(name = "created_at", updatable = false, insertable = false)
	private LocalDateTime createdAt;
}
