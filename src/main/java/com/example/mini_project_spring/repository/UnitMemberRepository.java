package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.UnitMember;

@Repository
public interface UnitMemberRepository extends JpaRepository<UnitMember, Long> {
	
	// 특정 유닛에 소속된 멤버들 (정렬은 memberPk 기준 추천)
    List<UnitMember> findByUnit_UnitIdOrderByMember_MemberPkAsc(Long unitId);

    // 특정 멤버가 속한 유닛들
    List<UnitMember> findByMember_MemberPkOrderByUnit_UnitIdAsc(Long memberPk);
}
