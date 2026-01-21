package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class ArtistListDto {
	
	private Long artistId;
    private String groupName;
    private String color;
    private String fontColor;
    private String eventType;
    private ImageDto primaryImage; // 있으면 주고 없으면 null

}
