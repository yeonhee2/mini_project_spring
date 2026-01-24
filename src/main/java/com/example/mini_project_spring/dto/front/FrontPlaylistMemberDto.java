package com.example.mini_project_spring.dto.front;

import java.util.List;

import com.example.mini_project_spring.domain.Member;
import com.example.mini_project_spring.domain.Playlist;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontPlaylistMemberDto {
	
	private Long id;
    private String name;
    private List<FrontPlaylistItemDto> playlist;
    
    public FrontPlaylistMemberDto(Member m, List<Playlist> playlists) {
        this.id = m.getMemberPk();          
        this.name = m.getName();
        this.playlist = playlists.stream()
                .map(FrontPlaylistItemDto::new)
                .toList();
    }

}
