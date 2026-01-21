package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class PlaylistDto {
	
	private Long playlistId;
    private Long memberPk;
    private String title;
    private String artist;
    private String youtube;
}
