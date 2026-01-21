package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class GroupScheduleDto {
	
	private Long scheduleId;
    private Long artistId;
    private Long unitId;
    private String castName;
    private String scheduleName;
    private java.time.LocalDate scheduleDate;
    private String type;
    private String eventKey;
}
