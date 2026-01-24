package com.example.mini_project_spring.dto.front;

import java.util.List;
import java.util.Map;

import com.example.mini_project_spring.domain.Album;
import com.example.mini_project_spring.domain.AlbumSubject;
import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.repository.projection.AlbumSubjectRow;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontAlbumDto {
	
	private String group; // 그룹명
    private List<FrontAlbumItemDto> music;
    
    public FrontAlbumDto(
            Artist a,
            List<Album> albums,
            Map<Long, List<AlbumSubjectRow>> subjectRowMap
    ) {
        this.group = a.getGroupName();

        this.music = albums.stream()
        		  .map(album -> new FrontAlbumItemDto(
        		      album,
        		      subjectRowMap.getOrDefault(album.getAlbumId(), List.of())
        		  ))
        		  .toList();
    }

}
