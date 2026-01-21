package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class ConcertDto {
	
	private Long concertId;
    private Long artistId;
    private Long unitId;
    private String title;
    private String country;
    private java.time.LocalDate concertDate;
    private String type;
}
