package com.example.mini_project_spring.dto.front;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontAlbumItemDto {
	
	private String groupsolo;
    private String color;
    private String musicformats;
    private String albumname;
    private String Releasedate;
    private String type; // "R" 등
}
