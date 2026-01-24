package com.example.mini_project_spring.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
	
	Optional<Admin> findByEmail(String email);
	Optional<Admin> findByEmailAndIsActiveTrue(String email);
	boolean existsByEmail(String email);
}
