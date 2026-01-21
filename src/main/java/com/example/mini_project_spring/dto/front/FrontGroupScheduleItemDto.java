package com.example.mini_project_spring.dto.front;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontGroupScheduleItemDto {
	
	private String cast;
    private String color;
    private String name;
    private String gpsdate;
    private String type;
}
