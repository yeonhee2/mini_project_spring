package com.example.mini_project_spring.dto.front;

import com.example.mini_project_spring.domain.AlbumActivity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontActivityItemDto {
	
	private String date;
    private String contentsname;
    private String url;
    
    public FrontActivityItemDto(AlbumActivity a) {
        this.date = a.getActivityDate() != null ? a.getActivityDate().toString() : null;
        this.contentsname = a.getContentName();
        this.url = a.getUrl();
    }

}
