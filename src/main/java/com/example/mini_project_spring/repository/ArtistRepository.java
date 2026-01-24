package com.example.mini_project_spring.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Artist;

@Repository
public interface ArtistRepository extends JpaRepository<Artist, Long> {
	
	List<Artist> findAllByOrderByDebutDateAsc();
	
	Optional<Artist> findByGroupName(String groupName);
	
	// (추천) 대소문자 무시 검색도 추가해두면 안전
    Optional<Artist> findByGroupNameIgnoreCase(String groupName);

}
