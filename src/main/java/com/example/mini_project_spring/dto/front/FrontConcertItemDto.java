package com.example.mini_project_spring.dto.front;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontConcertItemDto {
	
	private String artistname;
    private String color; 
	private String title;
    private String country;
    private String date;
    private String type;
}
