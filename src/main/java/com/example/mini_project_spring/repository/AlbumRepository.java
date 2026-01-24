package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Album;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {
	
	List<Album> findByArtist_ArtistIdOrderByReleaseDateDesc(Long artistId);
	
	List<Album> findByAlbumIdInOrderByReleaseDateDesc(List<Long> albumIds);
	
	 // 전체 그룹 앨범을 한번에 가져오기 위한 IN 메서드 (추가!)
    List<Album> findByArtist_ArtistIdInOrderByReleaseDateDesc(List<Long> artistIds);
	
}
