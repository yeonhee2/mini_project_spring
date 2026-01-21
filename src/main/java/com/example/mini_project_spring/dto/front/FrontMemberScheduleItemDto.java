package com.example.mini_project_spring.dto.front;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontMemberScheduleItemDto {
	
	private String memname;
    private String color;

    private String skddate;
    private String title;
    private String type;
}
