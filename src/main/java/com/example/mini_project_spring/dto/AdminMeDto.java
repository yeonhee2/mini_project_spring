package com.example.mini_project_spring.dto;

import com.example.mini_project_spring.domain.AdminRole;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminMeDto {
	
	private Long adminId;
	private String email;
	private AdminRole role;
	private boolean mustChangePassword;

}
