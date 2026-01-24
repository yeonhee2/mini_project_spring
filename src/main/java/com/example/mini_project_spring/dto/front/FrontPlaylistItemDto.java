package com.example.mini_project_spring.dto.front;

import com.example.mini_project_spring.domain.Playlist;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontPlaylistItemDto {
	
	private String title;
    private String artist;
    private String youtube;
    
    public FrontPlaylistItemDto(Playlist p) {
        this.title = p.getTitle();
        this.artist = p.getArtist();   // 컬럼명이 다르면 필드명만 맞춰줘
        this.youtube = p.getYoutube(); // 컬럼명이 다르면 필드명만 맞춰줘
    }
}
