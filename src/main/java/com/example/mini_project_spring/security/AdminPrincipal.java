package com.example.mini_project_spring.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.mini_project_spring.domain.Admin;

public class AdminPrincipal implements UserDetails {
	
	private static final long serialVersionUID = 1L;
	private final Admin admin;

	  public AdminPrincipal(Admin admin) {
	    this.admin = admin;
	  }

	  @Override
	  public Collection<? extends GrantedAuthority> getAuthorities() {
	    return List.of(
	      new SimpleGrantedAuthority("ROLE_" + admin.getRole().name())
	    );
	  }

	  @Override public String getPassword() { return admin.getPasswordHash(); }
	  @Override public String getUsername() { return admin.getEmail(); }

	  @Override public boolean isAccountNonExpired() { return true; }
	  @Override public boolean isAccountNonLocked() { return true; }
	  @Override public boolean isCredentialsNonExpired() { return true; }
	  @Override public boolean isEnabled() { return admin.isActive(); }
}
