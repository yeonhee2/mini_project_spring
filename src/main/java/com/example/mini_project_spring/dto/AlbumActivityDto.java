package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class AlbumActivityDto {
	
	private Long activityId;
    private Long albumId;
    private String category;
    private java.time.LocalDate activityDate;
    private String contentName;
    private String url;
    private Integer sortOrder;
}
