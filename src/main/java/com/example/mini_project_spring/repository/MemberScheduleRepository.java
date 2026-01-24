package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.MemberSchedule;

@Repository
public interface MemberScheduleRepository extends JpaRepository<MemberSchedule, Long> {
	
	@Query("""
	        select ms
	        from MemberSchedule ms
	        join fetch ms.member m
	        join fetch m.artist a
	        order by ms.scheduleDate
	    """)
	    List<MemberSchedule> findAllWithMember();

	    @Query("""
	        select ms
	        from MemberSchedule ms
	        join fetch ms.member m
	        join fetch m.artist a
	        where lower(a.groupName) = lower(:groupName)
	        order by ms.scheduleDate
	    """)
	    List<MemberSchedule> findByGroupNameIgnoreCaseWithMember(@Param("groupName") String groupName);
	    
}
