package com.example.mini_project_spring.dto.front;

import java.util.List;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.MemberSchedule;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontMemberScheduleDto {
	
	private String group;
    private List<FrontMemberScheduleItemDto> memskd;
    
    public FrontMemberScheduleDto(Artist a, List<MemberSchedule> schedules) {
        this.group = a.getGroupName();
        this.memskd = schedules.stream()
                .map(FrontMemberScheduleItemDto::new)
                .toList();
    }

}
