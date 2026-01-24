package com.example.mini_project_spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Concert;

@Repository
public interface ConcertRepository extends JpaRepository<Concert, Long> {
	
	@Query("""
		    select c
		    from Concert c
		    left join fetch c.artist a
		    left join fetch c.unit u
		    left join fetch u.artist pa
		    order by c.concertDate
		""")
		List<Concert> findAllWithArtistOrUnitOrderByConcertDateAsc();

		@Query("""
		    select c
		    from Concert c
		    left join fetch c.artist a
		    left join fetch c.unit u
		    left join fetch u.artist pa
		    where lower(coalesce(a.groupName, pa.groupName)) = lower(:groupName)
		    order by c.concertDate
		""")
		List<Concert> findByGroupNameIncludeUnit(@Param("groupName") String groupName);
	
}
