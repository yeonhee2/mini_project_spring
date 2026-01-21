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
public class ArtistDetailDto {
	
	private Long artistId;
    private String groupName;
    private LocalDate debutDate;

    private String color;
    private String fontColor;

    private String fanclubName;
    private LocalDate fanclubDate;

    private String eventType;
    private String youtubeUrl;
    private String xUrl;
    private String instagramUrl;
    private String shopUrl;
    private String fansUrl;
    private String tiktokUrl;
    private String embedSrc;

    private ImageDto primaryImage;
    private List<ImageDto> images;

    private List<MemberSimpleDto> members;
    private List<UnitSimpleDto> units;
    private List<AlbumSimpleDto> albums;
}
