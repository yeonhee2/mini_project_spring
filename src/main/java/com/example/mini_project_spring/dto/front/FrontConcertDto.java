package com.example.mini_project_spring.dto.front;

import java.util.List;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Concert;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontConcertDto {
	
	private String group;
    private List<FrontConcertItemDto> concertdate;
    
    // Artist + concerts → DTO 생성자
    public FrontConcertDto(Artist a, List<Concert> concerts) {
        this.group = a.getGroupName();
        this.concertdate = concerts.stream()
                .map(FrontConcertItemDto::new)
                .toList();
    }
}
