package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Playlist;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
	
	 // 여러 멤버(memberPk들) → 플레이리스트 한번에
    List<Playlist> findByMember_MemberPkInOrderByPlaylistIdAsc(List<Long> memberPks);

    // 단일 멤버(memberPk 하나) → 플레이리스트
    List<Playlist> findByMember_MemberPkOrderByPlaylistIdAsc(Long memberPk);

}
