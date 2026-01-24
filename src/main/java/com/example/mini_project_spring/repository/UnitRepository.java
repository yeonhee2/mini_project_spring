package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Unit;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {
	
	 // 특정 그룹(artistId)의 유닛 목록 (Unit.artist -> Artist.artistId)
    List<Unit> findByArtist_ArtistIdOrderByUnitIdAsc(Long artistId);

    // 전체 유닛 목록
    List<Unit> findAllByOrderByUnitIdAsc();
}
