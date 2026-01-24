package com.example.mini_project_spring.dto.front;

import java.util.List;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.GroupSchedule;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontGroupScheduleDto {
	
	private String group;
    private List<FrontGroupScheduleItemDto> sd;
    
    public FrontGroupScheduleDto(Artist a, List<GroupSchedule> schedules) {
        this.group = a.getGroupName();
        this.sd = schedules.stream()
                .map(FrontGroupScheduleItemDto::new)
                .toList();
    }
}
