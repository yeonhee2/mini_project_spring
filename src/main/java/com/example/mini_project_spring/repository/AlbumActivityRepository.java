package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.AlbumActivity;

@Repository
public interface AlbumActivityRepository extends JpaRepository<AlbumActivity, Long> {
	
	List<AlbumActivity> findByAlbum_AlbumIdOrderBySortOrderAscActivityDateAsc(Long albumId);
	
	@Query("""
	        select distinct aa.album.albumId
	        from AlbumActivity aa
	        where aa.album.artist.artistId = :artistId
	    """)
	    List<Long> findActiveAlbumIdsByArtistId(@Param("artistId") Long artistId);
}
