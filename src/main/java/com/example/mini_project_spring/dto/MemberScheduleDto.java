package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class MemberScheduleDto {
	
	private Long scheduleId;
    private Long memberPk;
    private java.time.LocalDate scheduleDate;
    private String title;
    private String type;
    private String eventKey;
}
