package com.example.mini_project_spring.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class MemberSimpleDto {
	
	private Long memberPk;
    private Long memberId;
    private String name;
    private LocalDate birthday;
    private String memberColor;
    private String memberFontColor;
    private ImageDto primaryImage;
}
