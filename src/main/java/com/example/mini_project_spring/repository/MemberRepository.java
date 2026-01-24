package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
	
	// 여러 아티스트용
	List<Member> findByArtist_ArtistIdInOrderByMemberPkAsc(List<Long> artistIds);
	
	// 단일 아티스트용
    List<Member> findByArtist_ArtistIdOrderByMemberPkAsc(Long artistId);
    
    List<Member> findAllByOrderByMemberPkAsc();
}
