package com.example.mini_project_spring.dto.front;

import java.util.List;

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

}
