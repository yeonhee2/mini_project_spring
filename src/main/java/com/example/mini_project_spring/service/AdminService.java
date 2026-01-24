package com.example.mini_project_spring.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mini_project_spring.domain.Admin;
import com.example.mini_project_spring.dto.AdminMeDto;
import com.example.mini_project_spring.dto.AdminPasswordChangeRequest;
import com.example.mini_project_spring.repository.AdminRepository;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminService {
	
	private final AdminRepository adminRepository;
	private final PasswordEncoder passwordEncoder;
	
	@Transactional(readOnly = true)
	public AdminMeDto me(String email) {
		String normalized = email == null ? "" : email.trim().toLowerCase();
		
		Admin a = adminRepository.findByEmailAndIsActiveTrue(normalized)
			.orElseThrow(() -> new IllegalArgumentException("admin not found"));
		
		return new AdminMeDto(a.getAdminId(), a.getEmail(), a.getRole(), a.isMustChangePassword());
	}
	
	public void changePassword(String email, AdminPasswordChangeRequest req) {
		if (req == null) throw new IllegalArgumentException("request body is required");

	    String normalized = email == null ? "" : email.trim().toLowerCase();
	    
		Admin a = adminRepository.findByEmailAndIsActiveTrue(normalized)
				.orElseThrow(() -> new IllegalArgumentException("admin not found"));
		
		String current = req.getCurrentPassword();
	    String next = req.getNewPassword();
		
	    if (current == null || current.isBlank()) {
	        throw new IllegalArgumentException("currentPassword is required");
	    }
	    if (next == null || next.isBlank()) {
	        throw new IllegalArgumentException("newPassword is required");
	    }
	    if (next.length() < 8) {
	        throw new IllegalArgumentException("new password must be at least 8 chars");
	    }

	    if (!passwordEncoder.matches(current, a.getPasswordHash())) {
	        throw new IllegalArgumentException("current password mismatch");
	    }

	    if (passwordEncoder.matches(next, a.getPasswordHash())) {
	        throw new IllegalArgumentException("new password must be different");
	    }
		
		a.setPasswordHash(passwordEncoder.encode(next));
		a.setMustChangePassword(false); // 첫 로그인 강제 해제
	}

}
