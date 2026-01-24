package com.example.mini_project_spring.repository.projection;

public interface AlbumSubjectRow {
	
	Long getAlbumId();        // albums.album_id
    String getSubjectType();  // GROUP/SOLO/UNIT
    String getSubjectName();  // coalesce(그룹명, 멤버명, 유닛명)
    
    String getTitle();        // album_subjects.title (더블타이틀용)
}
