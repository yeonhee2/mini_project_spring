package com.example.mini_project_spring.dto.front;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontAlbumDetailDto {
	
	private String name;        // albumDetail.name
    private String title;       // albumDetail.title
    private String releaseDate; // albumDetail.releaseDate (문자열)
    private String images;      // albumDetail.images (대표 이미지 url)
    private String color;       // albumDetail.color (브랜드 컬러 fallback용)

    @JsonProperty("Youtube")
    private Object youtube;     // " " 또는 List<FrontActivityItemDto>

    private Object musicbroadcast; // " " 또는 List<FrontActivityItemDto>
    private Object fancam;         // " " 또는 List<FrontActivityItemDto>
    private Object radio;          // " " 또는 List<FrontActivityItemDto>
    private Object tvshow;         // " " 또는 List<FrontActivityItemDto>
}
