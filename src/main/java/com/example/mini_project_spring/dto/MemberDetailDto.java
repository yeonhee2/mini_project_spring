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
public class MemberDetailDto {
	
	private Long memberPk;
    private Long artistId;
    private String name;

    private String instagramUrl;
    private String youtubeUrl;
    private String xUrl;
    private String x2Url;

    private ImageDto primaryImage;
    private List<ImageDto> images;

    private List<MemberScheduleDto> schedules;
    private List<PlaylistDto> playlist;
}
