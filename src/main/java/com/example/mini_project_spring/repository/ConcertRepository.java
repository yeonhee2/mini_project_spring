package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Concert;

@Repository
public interface ConcertRepository extends JpaRepository<Concert, Long> {
	
	// 목록용 (여러 아티스트)
    List<Concert> findByArtist_ArtistIdInOrderByConcertDateAsc(List<Long> artistIds);
    
    // 단건용 (한 아티스트)
    List<Concert> findByArtist_ArtistIdOrderByConcertDateAsc(Long artistId);
}
