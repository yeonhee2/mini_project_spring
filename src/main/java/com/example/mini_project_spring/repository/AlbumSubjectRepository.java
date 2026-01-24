package com.example.mini_project_spring.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.AlbumSubject;
import com.example.mini_project_spring.repository.projection.AlbumSubjectRow;

@Repository
public interface AlbumSubjectRepository extends JpaRepository<AlbumSubject, Long> {
	
	List<AlbumSubject> findByAlbum_AlbumIdIn(List<Long> albumIds);
	
	/**
     * album_id 목록으로 subjectType + subjectName(그룹/멤버/유닛 이름)을 한 번에 조회
     * - 그룹이면 artists.groupName
     * - 솔로면 members.name
     * - 유닛이면 units.unitName
     */
	@Query("""
			  select
			    s.album.albumId as albumId,
			    s.subjectType as subjectType,
			    coalesce(ar.groupName, m.name, u.unitName) as subjectName,
			    s.titleName as title
			  from AlbumSubject s
			  left join Artist ar on ar.artistId = s.subjectArtistId
			  left join Member m on m.memberPk = s.subjectMemberPk
			  left join Unit u on u.unitId = s.subjectUnitId
			  where s.album.albumId in :albumIds
			  order by s.album.albumId asc, s.id asc
			""")
			List<AlbumSubjectRow> findSubjectRowsByAlbumIds(@Param("albumIds") List<Long> albumIds);
    
	// 상세용: 더블타이틀 전체 가져오기
	  @Query("""
	    select s.titleName
	    from AlbumSubject s
	    where s.album.albumId = :albumId
	    order by s.id asc
	  """)
	  List<String> findTitleNamesByAlbumId(@Param("albumId") Long albumId);
	
    Optional<AlbumSubject> findFirstByAlbum_AlbumIdAndSubjectTypeOrderByIdAsc(Long albumId, String subjectType);

}
