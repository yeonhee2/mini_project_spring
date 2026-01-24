package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.GroupSchedule;

@Repository
public interface GroupScheduleRepository extends JpaRepository<GroupSchedule, Long> {
	

	 @Query("""
		        select gs
		        from GroupSchedule gs
		        join fetch gs.artist a
		        order by gs.scheduleDate
		    """)
		    List<GroupSchedule> findAllWithArtistOrderByScheduleDateAsc();

		    @Query("""
		        select gs
		        from GroupSchedule gs
		        join fetch gs.artist a
		        where lower(a.groupName) = lower(:groupName)
		        order by gs.scheduleDate
		    """)
		    List<GroupSchedule> findByGroupNameIgnoreCaseWithArtist(@Param("groupName") String groupName);
}
