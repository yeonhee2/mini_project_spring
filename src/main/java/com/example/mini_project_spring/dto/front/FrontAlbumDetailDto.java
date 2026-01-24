package com.example.mini_project_spring.dto.front;

import java.util.List;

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
	private String title;       // 표시용: "꿈의 버스 / INSIDE OUT"
    private List<String> titles; // 원본 리스트(더블타이틀)
    private String releaseDate; // albumDetail.releaseDate (문자열)
    private String images;      // albumDetail.images (대표 이미지 url)
    private String color;       // albumDetail.color (브랜드 컬러 fallback용)

    @JsonProperty("Youtube")
    private Object youtube;     // " " 또는 List<FrontActivityItemDto>

    private Object musicbroadcast; // " " 또는 List<FrontActivityItemDto>
    private Object fancam;         // " " 또는 List<FrontActivityItemDto>
    private Object radio;          // " " 또는 List<FrontActivityItemDto>
    private Object tvshow;         // " " 또는 List<FrontActivityItemDto>
    
    public static Object blankOrList(List<FrontActivityItemDto> list) {
        // 없으면 " "
        return (list == null || list.isEmpty()) ? " " : list;
    }
}
