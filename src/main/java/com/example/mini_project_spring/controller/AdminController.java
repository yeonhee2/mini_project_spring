package com.example.mini_project_spring.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mini_project_spring.common.ApiResponse;
import com.example.mini_project_spring.dto.AdminMeDto;
import com.example.mini_project_spring.dto.AdminPasswordChangeRequest;
import com.example.mini_project_spring.service.AdminService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {
	
	private final AdminService adminService;
	
	@GetMapping("/me")
	public ApiResponse<AdminMeDto> me(Authentication auth) {
		AdminMeDto me = adminService.me(auth.getName());
		return ApiResponse.success(me);
	}
	
	@PostMapping("/change-password")
	public ApiResponse<Void> changePassword(
			Authentication auth,
		    @RequestBody AdminPasswordChangeRequest req
	) {
		adminService.changePassword(auth.getName(), req);
		return ApiResponse.success(null, "비밀번호가 변경되었습니다.");
	}
	

}
