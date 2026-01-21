package com.example.mini_project_spring.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class AlbumSimpleDto {
	
	private Long albumId;
    private String albumName;
    private String musicFormat;
    private LocalDate releaseDate;
    private String eventType;
    private String color;
    private ImageDto primaryImage;
}
