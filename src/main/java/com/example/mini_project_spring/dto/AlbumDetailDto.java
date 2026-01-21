package com.example.mini_project_spring.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class AlbumDetailDto {
	
	private Long albumId;
    private Long artistId;
    private String albumName;
    private String musicFormat;
    private java.time.LocalDate releaseDate;
    private String eventType;
    private String color;

    private ImageDto primaryImage;
    private List<ImageDto> images;

    private List<AlbumActivityDto> activities;
    private List<AlbumSubjectDto> subjects;
}
