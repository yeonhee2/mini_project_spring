package com.example.mini_project_spring.dto.front;

import java.util.List;

import com.example.mini_project_spring.domain.Album;
import com.example.mini_project_spring.domain.AlbumSubject;
import com.example.mini_project_spring.repository.projection.AlbumSubjectRow;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontAlbumItemDto {
		
		private Long albumId;
	    private String groupsolo;     // GROUP/SOLO/UNIT (뱃지/구분용)
	    private String subjectName;   // 표시용 이름(그룹/멤버/유닛)

	    private String color;
	    private String musicformats;
	    private String albumname;
	    private List<String> titles; 
	    private String Releasedate;
	    private String type;

	    // rows 기반 생성자 (Album + subjectRow)
	    public FrontAlbumItemDto(Album album, List<AlbumSubjectRow> rows) {
	        this.albumId = album.getAlbumId();

	        AlbumSubjectRow first = rows.isEmpty() ? null : rows.get(0);
	        this.groupsolo = first != null ? first.getSubjectType() : null;
	        this.subjectName = first != null ? first.getSubjectName() : null;

	        this.titles = rows.stream()
	            .map(AlbumSubjectRow::getTitle)
	            .filter(t -> t != null && !t.isBlank())
	            .distinct()
	            .toList();

	        this.color = album.getColor();
	        this.musicformats = album.getMusicFormat();
	        this.albumname = album.getAlbumName();
	        this.Releasedate = album.getReleaseDate() != null ? album.getReleaseDate().toString() : null;
	        this.type = album.getEventType();
	    }
}
