package com.example.mini_project_spring.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.mini_project_spring.domain.Admin;
import com.example.mini_project_spring.repository.AdminRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminDetailsService implements UserDetailsService {
	
	private final AdminRepository adminRepository;

	  @Override
	  public UserDetails loadUserByUsername(String email)
	      throws UsernameNotFoundException {

	    Admin admin = adminRepository.findByEmailAndIsActiveTrue(email)
	        .orElseThrow(() ->
	            new UsernameNotFoundException("Admin not found: " + email));

	    return new AdminPrincipal(admin);
	  }
}
