package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminPasswordChangeRequest {
	
	private String currentPassword;
	private String newPassword;

}
